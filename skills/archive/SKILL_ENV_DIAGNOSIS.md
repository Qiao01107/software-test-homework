# software-testing-lab v1.0 候选版 JUnit 环境诊断与复验

- 日期：2026-10-16（Asia/Shanghai）
- 范围：仅使用此前独立合成项目 C:\Users\Qiao\AppData\Local\Temp\software-testing-lab-validation-5dab8671 及其本次诊断副本。
- 原参考：SKILL_VALIDATION.md。未访问正式 Lab1、Lab2、Lab3 的源码、测试或 A/B/C 报告；未开展正式 C 组测试。
- 证据目录：C:\Users\Qiao\AppData\Local\Temp\software-testing-lab-validation-5dab8671\env-diagnosis-20261016
- 本轮未修改 Skill 四个核心文件，也未修改合成业务源码逻辑、JUnit 测试源码或断言期望。

## 1. 结论

原先的 GateRules “cannot find symbol” 可在受限执行环境中复现，但在相同项目文件、相同目录副本、相同 Maven 命令的非沙箱对照中消失。最有力的定位是受限执行环境下 Java 编译器读取类路径文件异常，而不是 GateRules 的 package、测试调用方式或业务源码本身有误。受限环境执行 Maven 前出现 “Access is denied.”；独立 javac 探针在读取临时 JAR 时明确抛出 java.nio.file.AccessDeniedException。具体由哪一条 Windows/Codex 权限规则触发，尚未查明，不应把该底层机制写成已证实事实。

经受控权限运行后，常规 JUnit 5 直接调用成功编译并实际执行 2 个测试：1 通过、1 断言失败、0 错误、0 跳过。退出码仍为 1，是合成样例的断言失败，不能报告为“构建成功”，也不能误判为编译或环境错误。受限 CLI 的构建在 testCompile 中止，JUnit 未执行，绝不能把 CLI 进程自身的退出码 0 当成 Maven 成功。

## 2. 项目、配置与文件核对

此前“普通 Maven 成功”的 DirectCompileTest 与“CLI 失败”的 FeeBoundaryTest 是不同测试文件，前者 1 个测试、后者 2 个测试；尽管当时业务源码与 pom.xml 哈希相同，不能据此认定构建条件完全一致。本次从原 FeeBoundaryTest 副本提取 pom.xml、SPEC.md、GateRules.java、FeeBoundaryTest.java，建立 plain 与 cli 两个没有 target 目录的副本。两个副本的相应文件哈希逐项相同：

| 文件 | 初始 SHA-256 |
| --- | --- |
| pom.xml | 4AA13875E3E81CFBD07F3EE4DAF00581C024379F9C926DD87500DB32571F916A |
| SPEC.md | 06683F2235595E6313ADFF5E85EC96D0DACF31B8375528C046EE19BB08AB3725 |
| src/main/java/validation/GateRules.java | 06CEFB21D2026D995648D8C51B74FD95992DD243C06029EFF6E480B1D8F3EDC3 |
| src/test/java/validation/FeeBoundaryTest.java | E44941AA40EA329C00BB1114827EF653BE6904DD707921644C5DE1213F3CC830 |

主类和测试类均声明 package validation。pom.xml 的 groupId 为 validation，Java release 为 21，JUnit Jupiter 为 5.12.2，compiler 插件为 3.13.0，Surefire 为 3.5.2。标准源码路径和测试路径分别为 src/main/java/validation 与 src/test/java/validation；编译输出分别为 target/classes/validation/GateRules.class 与 target/test-classes/validation/FeeBoundaryTest.class。

受限运行的 target/classes/validation/GateRules.class 确实存在，大小 679 字节，SHA-256 为 3002236C8E5F1C81CE951F997EB185EF0A0D879C4EB0D4EDA58E708531F4F880；javap 能识别 public final class validation.GateRules 及 fee(int) 方法。Maven -X 日志中的 testCompile 类路径包含该副本的 target/classes，但受限 javac 仍未解析此类。非沙箱交叉运行生成了 FeeBoundaryTest.class 并进入 Surefire。

## 3. CLI 与普通 Maven 环境对照

| 项目 | 受限 Codex CLI | 普通非沙箱 Maven |
| --- | --- | --- |
| 工作目录 | 证据目录下 cli | 证据目录下 plain；另对 cli 原目录交叉复验 |
| 执行方式 | codex exec --json -s workspace-write --skip-git-repo-check -C <cli 目录>；内部 PowerShell -NoProfile | PowerShell 直接执行；受控非沙箱权限 |
| Java / javac | Oracle JDK 21.0.11 | Oracle JDK 21.0.11 |
| Maven | 3.9.16，D:\CodeTools\Apache\apache-maven-3.9.16 | 相同 |
| JAVA_HOME | D:\CodeTools\Java\jdk-21.0.11 | 相同 |
| MAVEN_HOME | D:\CodeTools\Apache\apache-maven-3.9.16 | 相同 |
| M2_HOME、MAVEN_OPTS、JAVA_TOOL_OPTIONS、_JAVA_OPTIONS、CLASSPATH、MAVEN_ARGS | 均未设置 | 均未设置 |
| java / javac 命令路径 | C:\Program Files\Common Files\Oracle\Java\javapath 中的 exe | 相同 |
| mvn 命令路径 | D:\CodeTools\Apache\apache-maven-3.9.16\bin\mvn.cmd | 相同 |
| 可见权限现象 | Maven 输出前有 “Access is denied.”；testCompile 找不到 GateRules | 无该前缀；testCompile 成功 |

因此，所核对的 Java/Maven 版本、相关变量、命令路径、pom、源码与测试源码均未解释差异；可观察到的差别是执行权限与 shell 启动方式。shell 参数差异本身未被单独证明为原因。受限普通 PowerShell 也复现了相同编译失败，而非沙箱普通 Maven 在同一个 cli 副本上通过测试编译，进一步支持权限环境是关键因素。

## 4. 离线 clean 插件与最小修正

原 pom.xml 没有固定 clean 插件版本。首次按要求执行 mvn -o clean test 时，普通 Maven 退出码 1，在编译前即报本地缺少 maven-clean-plugin:3.2.0，离线模式无法从 aliyun-maven 获取；这是依赖环境失败，不能算 JUnit 执行结果。日志：plain-mvn-o-clean-test.log。

为完成“干净副本 + 精确命令”的复验，仅在两个临时诊断副本的 pom.xml 中同样加入本机已缓存的 maven-clean-plugin:3.3.2。修改后的两个 pom.xml SHA-256 均为 2AB9E1FA7CAC9C0DD2E6227325B7B00DA9DA3AB497891A7E901E0C118229944A，差异见 pom-diff.patch。原项目 pom.xml 已保存为 pom-original.xml。没有改动 Skill、业务源码、测试源码、测试数量或预期结果；此配置只服务本次离线诊断，未作为通用 Skill 规则。

## 5. 命令、退出码、原始日志与测试数量

以下退出码均为 Maven 实际退出码；“未执行”表示未进入 Surefire，不能填作成功的 0 测试。所有相对日志路径均位于上述证据目录。

| 运行 | 命令与环境 | Maven 退出码 | 阶段与实际 JUnit 数量 | 原始证据 |
| --- | --- | ---: | --- | --- |
| D1 | 原 pom，plain，受限：mvn -o clean test | 1 | 缺少离线 clean 3.2.0；编译和 JUnit 均未执行 | plain-mvn-o-clean-test.log |
| D2 | 原 pom，plain，受限：mvn -o test | 1 | testCompile 找不到 GateRules；JUnit 未执行 | plain-mvn-o-test-initial.log |
| D3 | 原 pom，cli，受限 CLI 内：mvn -o test | 1 | testCompile 找不到 GateRules；JUnit 未执行 | cli-initial-trace.jsonl、cli-initial-maven-output.log |
| D4 | 原 pom，plain，非沙箱：mvn -o test | 1 | testCompile 成功；2 执行，1 通过、1 失败、0 错误、0 跳过 | plain-unsandboxed-mvn-o-test.log |
| D5 | 固定 clean 3.3.2 后，plain，非沙箱：mvn -o clean test | 1 | clean/compile/testCompile/Surefire 均执行；2 执行，1 通过、1 失败、0 错误、0 跳过 | plain-unsandboxed-mvn-o-clean-test.log；plain/target/surefire-reports/TEST-validation.FeeBoundaryTest.xml |
| D6 | 相同配置，cli，受限 CLI 内：mvn -o clean test | 1 | clean/compile 完成，testCompile 找不到 GateRules；Surefire 未执行 | cli-clean-trace.jsonl、cli-clean-maven-output.log |
| D7 | 同一 cli 副本，非沙箱交叉运行：mvn -o clean test | 1 | clean/compile/testCompile/Surefire 均执行；2 执行，1 通过、1 失败、0 错误、0 跳过 | cli-copy-unsandboxed-mvn-o-clean-test.log；cli/target/surefire-reports/TEST-validation.FeeBoundaryTest.xml |

D3/D6 的 codex exec 外层进程退出码是 0，代表代理会话正常结束；其中 Maven 的退出码均为 1。D6 的清理和主类编译日志显示 target/classes/validation/GateRules.class 已生成，target/test-classes/validation/FeeBoundaryTest.class 尚未生成，且没有 Surefire 报告。D7 在相同路径和文件上重新 clean 后产生测试类与 Surefire XML，排除了旧 target 产物导致对照成立的可能。

D5/D7 的失败证据为 FeeBoundaryTest.tenWeightCostsTen（测试源码第 15 行）：expected: <10> but was: <20>。zeroWeightCostsFive 通过。这是合成样例中真实执行后的断言差异；本轮只记录，不修改被测程序或预期。原始错误全文和各阶段输出保留在上列日志与 XML 中。附加诊断日志 plain-mvn-o-X-test.log 显示 testCompile 类路径；plain-javac-probe-en2.log 显示受限 javac 的类路径搜索；临时 JAR 探针抛出 AccessDeniedException。探针文件均位于证据目录，未进入 Skill。

## 6. 对 Skill 与 v1.0 冻结的判断

本次没有证据表明需要修改 software-testing-lab 的指令：它要求区分编译/环境失败与业务断言失败、记录实际执行数量、不得修改业务源码，本次诊断均可按这些规则如实报告。四个核心文件的 SHA-256 与前次验证记录一致；未对 Skill 做任何改动。

当前不建议直接正式冻结 v1.0。虽然已证明常规 JUnit 5 直接调用在非沙箱环境可编译并真实执行 2 个测试，但目标受限 Codex CLI 环境仍在 testCompile 失败。最小后续措施是为独立临时项目中的 Maven/Javac 类路径读取配置受控可用的执行权限，再在新 Codex 会话中显式加载 Skill，原样运行直接调用的 JUnit 测试并保存完整命令、日志、Surefire XML 和非零执行数量。完成该目标环境复验后，再决定正式冻结；不需要为绕过本地权限问题增加反射或修改 Skill。正式课程实验及 C 组测试仍未开展。
