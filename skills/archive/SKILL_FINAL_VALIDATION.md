# software-testing-lab v1.0 候选版最终验证报告

- 验证日期：2026-10-16（Asia/Shanghai）
- 执行方式：当前 Codex 聊天会话直接读取 Skill 并调用 Maven；未启动嵌套 codex exec 会话。
- Skill 安装位置：C:\Users\Qiao\AppData\Local\Temp\software-testing-lab-validation-5dab8671\.agents\skills\software-testing-lab
- 合成项目工作目录：C:\Users\Qiao\AppData\Local\Temp\software-testing-lab-validation-5dab8671\env-diagnosis-20261016\cli
- 本轮证据目录：C:\Users\Qiao\AppData\Local\Temp\software-testing-lab-validation-5dab8671\final-validation-20261016
- 边界：未访问正式 Lab1、Lab2、Lab3 源码或其测试报告；未开展课程正式 C 组测试；未修改合成业务源码、测试期望值或 Skill 四个核心文件。

## 1. 验证结论

| 判断项 | 结果 | 证据与边界 |
| --- | --- | --- |
| Skill 实际加载并使用 | 是：本聊天响应显式调用，实际读取 SKILL.md、报告模板与对比规则，并按 execute 流程保留运行和失败分类证据 | skill-load-evidence.log、当前会话的 Get-Content 工具输出；本聊天没有另行核验技能选择器的自动发现状态，前次 SKILL_VALIDATION.md 已记录新会话发现与读取轨迹 |
| 常规 JUnit 5 直接调用编译 | 授权构建中成功 | FeeBoundaryTest.java 直接调用 GateRules.fee；target/test-classes/validation/FeeBoundaryTest.class 已生成，无反射绕过 |
| JUnit 实际执行且数量大于 0 | 是：2 个执行，1 通过、1 断言失败、0 错误、0 跳过 | Maven 日志及 TEST-validation.FeeBoundaryTest.xml、validation.FeeBoundaryTest.txt |
| 失败分类 | 正确区分 | 受限构建为 testCompile/权限环境异常，JUnit 未执行；授权构建为 Surefire 中的业务断言差异 |
| 正式冻结 v1.0 | 建议冻结，技术验证条件已满足 | 前次唯一阻断的直接调用在本轮经当前界面的构建授权后得到真实非零执行；运行该环境时仍需对必要 Maven 命令使用受控权限 |

这一结论只针对通用 Skill 的候选版验证，不表示合成项目的所有测试通过，也不保证未来课程项目在任何权限配置下都能直接构建。

## 2. Skill 加载与项目基线

本轮用户显式调用 $software-testing-lab。本聊天首先通过 Get-Content -Raw 实际读取安装副本中的 SKILL.md、references/report-template.md 和 references/comparison-rubric.md，也读取 README.md 以核对安装说明。安装副本的 SKILL.md SHA-256 为 78A6E93E0B564A6F39AA745324595B5CE227AB1EBED160AFF0C769D0890B3222，与统一维护目录的版本一致；两份参考文件哈希分别为 AC741AF972AA1BAB0753A47F6DBBCCCB78ECC2FDB0E4B0CF8EB0776619E1BE49 和 CDE7E03B69FE669BA1DA1D59F6FDD9A6B3C25BC707B23F9FF3CE0170BB367618。实际读取命令、时间、路径与哈希保存在 skill-load-evidence.log。这里的“加载”指本会话实际读取并执行其指令；本会话没有以技能选择器状态推断加载。

合成规格 SPEC.md 明确 fee(weight) 在 0～2 返回 5，在 3～10 返回 10。既有 JUnit 5 测试 FeeBoundaryTest.java 与主类同属 package validation，通过 GateRules.fee(0) 和 GateRules.fee(10) 两次普通静态调用断言上述期望。业务源码位于 src/main/java/validation/GateRules.java，测试位于 src/test/java/validation/FeeBoundaryTest.java。JUnit Jupiter 5.12.2、Maven 3.9.16、Java 21.0.11；pom.xml 已在前次环境诊断中固定本地缓存的 maven-clean-plugin 3.3.2，本轮未改配置。环境版本及变量见 environment-sandboxed.log。

运行后源文件及配置哈希与运行前一致：GateRules.java 为 06CEFB21D2026D995648D8C51B74FD95992DD243C06029EFF6E480B1D8F3EDC3；FeeBoundaryTest.java 为 E44941AA40EA329C00BB1114827EF653BE6904DD707921644C5DE1213F3CC830；SPEC.md 为 06683F2235595E6313ADFF5E85EC96D0DACF31B8375528C046EE19BB08AB3725；pom.xml 为 2AB9E1FA7CAC9C0DD2E6227325B7B00DA9DA3AB497891A7E901E0C118229944A。完整清单在 post-run-hashes.txt。

## 3. 真实执行与原始证据

两次运行的工作目录均为上述合成项目目录，完整实际命令均为 mvn -o clean test。两次 Maven 退出码均为 1，但失败阶段及意义不同。

| 运行 ID | 运行时间（Asia/Shanghai） | 当前界面权限 | 到达阶段 | JUnit 实际结果 | 原始证据 |
| --- | --- | --- | --- | --- | --- |
| FV-20261016-S | 17:19:16～17:19:18 | 默认受限 | clean、compile 后在 testCompile 失败；未到达 Surefire | 未执行；发现数无法由 Surefire 确认；不可报告为“0 测试成功” | run-sandboxed.status、maven-sandboxed.log |
| FV-20261016-A | 17:19:54～17:19:57 | 仅对必要 Maven 构建使用当前界面的受控授权 | clean、compile、testCompile、Surefire 均到达 | Surefire 发现并执行 2 个；通过 1、断言失败 1、错误 0、跳过 0 | run-authorized.status、maven-authorized.log、TEST-validation.FeeBoundaryTest.xml、validation.FeeBoundaryTest.txt |

受限运行日志首先出现原始文本 “Access is denied.”，随后测试源码第 10、15 行无法解析 GateRules；当时 target/classes/validation/GateRules.class 存在，但测试类文件不存在，且无本轮 Surefire 结果。按 Skill 规则归为构建/执行环境异常，不能记为业务缺陷，也不能把 Maven 退出码 1 与后续断言失败混为一谈。

在用户授权范围内，仅对相同的 mvn -o clean test 命令启用当前界面的构建权限机制；未改全局安全配置、源码、测试或 pom.xml。授权后测试源码成功编译，Surefire XML 属性 tests=2、failures=1、errors=0、skipped=0。Maven 仍返回 1，因为测试断言失败；不得描述为 BUILD SUCCESS。

Surefire 还生成一个 dumpstream 文件，记录了关于类路径绝对路径及不同根目录的警告；它没有阻断本次 2 个 JUnit 用例的发现和执行。原始文件 2026-10-16T17-19-56_746.dumpstream 已保存在证据目录。

## 4. 用例结果、失败分类和复现

| 用例 | 规格期望 | 本轮实际 | 分类与证据 |
| --- | --- | --- | --- |
| zeroWeightCostsFive，输入 0 | 返回 5 | 通过 | TEST-validation.FeeBoundaryTest.xml 中该测试无 failure |
| tenWeightCostsTen，输入 10 | 返回 10 | 返回 20 | 断言失败；validation.FeeBoundaryTest.txt 和 Maven 日志均定位到 FeeBoundaryTest.java 第 15 行，原文 expected: <10> but was: <20> |

该断言期望来自独立合成规格，不是从程序当前行为倒推。授权运行排除了本轮环境/编译异常；测试代码直接调用目标方法，失败可复现，因此将其归为合成样例的业务行为与规格不符。该失败只计一个独立问题；没有改动程序以让用例通过。未进行 JaCoCo 或其他覆盖率测量，不填写推测覆盖率。

最短复现方式：在上述合成项目工作目录，以当前界面针对该 Maven 构建命令的受控权限执行 mvn -o clean test，再检查 target/surefire-reports/TEST-validation.FeeBoundaryTest.xml。若以默认受限权限运行，应先核对 testCompile 与 “Access is denied.”，不能把未执行的 JUnit 计为测试结果。

## 5. 文件变更与冻结建议

本轮新增的持久文件为本报告与证据目录中的命令日志、状态、Skill 读取记录、Surefire 报告及哈希清单；Maven clean/test 重新生成临时项目的 target 构建产物。统一维护目录内 SKILL.md、README.md、references/report-template.md、references/comparison-rubric.md 的哈希均与前次审查/诊断记录一致，没有修改。未新增测试依赖、脚本或反射代码。

前次 SKILL_VALIDATION.md 已证明新会话能够发现并实际读取 Skill、测试方法选择和异常分类符合预期，但直接调用 JUnit 因未定位的 CLI 执行环境异常被阻断。本轮在当前聊天中实际读取并使用相同 Skill，重现了受限错误，再通过仅针对 Maven 的授权使常规直接调用成功编译并执行非零数量的 JUnit 测试。结合两轮证据，原有阻断项属于运行权限问题，不需修改 Skill 指令。因此建议将当前候选版正式冻结为 v1.0；使用该环境时应保留必要构建命令的权限申请与原始日志。是否执行版本冻结仍由用户决定。
