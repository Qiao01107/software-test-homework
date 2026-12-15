# 实验四：JUnit 单元测试之错误和异常处理

## 基本信息与环境

组别 skills，使用 software-testing-lab 的 execute 模式。目的是观察 JUnit 的 Failure/Error 差异，检查 Student 的异常和正常返回契约。被测程序是用户补齐的 `code/software-testing/src/main/java/com/example/lab4/Calculator.java` 与 `Student.java`；没有修改这两个原文件。测试源码包名为 `study.myconnect.cn`，通过 import 使用原业务类。

运行环境：Windows 11（Maven 报 OS 10.0、amd64），Oracle JDK 21.0.11，Apache Maven 3.9.16，JUnit 4.13.2，传递依赖 Hamcrest Core 1.3，Compiler Plugin 3.13.0，Surefire 3.5.2，实际运行器 `org.apache.maven.surefire.junit4.JUnit4Provider`。日志还显示 clean 3.2.0、resources 3.4.0。环境原始输出见 `evidence/environment.log`。

最初读取主工程 pom 时只有 JUnit Jupiter 5.12.2。为避免执行其他组测试，新增本组独立 pom，保留 Java21、Compiler/Surefire 版本，仅引入 JUnit4 测试依赖，并直接限定编译用户 lab4 源码。本组未修改原工程 pom，初读归档副本为 `evidence/source/project-original-pom.xml`。最终核对时观察到主工程 pom 在本次执行期间被外部增加 JUnit4 和 Vintage 依赖，见 `evidence/source/project-pom-observed-at-delivery.xml`；未追查其他组产物，未回退该变更。本组使用自己的独立 pom，最终冻结哈希一致，不受主工程 pom 此项变化影响。

最终 Calculator SHA-256：`1E9A785C84AB2DB4025B133A3E23C9DECEB4D4ED4B8BBD7E76357608CAE94759`。

最终 Student SHA-256：`2FBB0BEA7CC6390BAA8BE5C1EDC06AEA9B1793D5FDD97293361BBF1A5B6AE7D8`。

文件内容版本以哈希为准，Git 基线 commit 不能替代执行中用户新增源码的哈希。执行前后的两类哈希检查均已完成，见 `evidence/result-summary.json`。

## 需求与测试设计

Calculator 两个断言严格照原题保留。Student 以 ≤0、1–17、≥18 三个等价类及0/1、17/18相邻边界设计六个测试。每条用例和需求追踪见 `test_cases.md`，异常消息的规格来源与歧义见 `analysis.md`。

异常测试使用 JUnit4 的 @Rule ExpectedException，先 expect 类型、再 expectMessage(equalTo(完整字符串))，最后调用目标方法。ExpectedException.none() 在该版本有弃用提示，题目明确要求使用该类，因此保留；不是编译失败，也没有改用 JUnit5 assertThrows。

## 实际执行

每轮工作目录均为 `D:/School/3/up/软测/docs/lab4/skills`，命令均为 `mvn clean test`，时间为 Asia/Shanghai（UTC+08:00）。脚本只负责重定向完整输出、记录退出码和归档，没有忽略测试失败配置。

| 运行ID | 起止时间（2026-12-15，+08:00） | 对象/状态 | 发现并执行 | 通过 | Failure | Error | 跳过 | 退出码 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 20261215T191133+0800 | 19:11:33.971–19:11:35.503 | 转录版，依赖缓存写入失败，未进入测试 | 0 | 不适用 | 不适用 | 不适用 | 不适用 | 1 |
| 20261215T191219+0800 | 19:12:19.861–19:12:26.447 | 转录版，已执行，仅作历史记录 | 8 | 6 | 1 | 1 | 0 | 1 |
| 20261215T191703+0800 | 19:17:03.045–19:17:06.088 | 用户补齐原文件，最终轮，已执行 | 8 | 6 | 1 | 1 | 0 | 1 |

每轮日志和 execution.json 位于 `evidence/runs/<运行ID>/`。首轮无 Surefire 报告，不能当作有效成功执行。第二轮包含依赖下载，Maven 总时间5.278秒；最终轮缓存已就绪，总时间1.779秒，二者不是纯测试速度对比。

最终目标类发现数2，测试方法发现数和执行数均为8。XML 中 testcase 节点计数与 suite 属性相符；没有 skipped 节点。通过数=8−1−1−0=6，并与六个 Student 方法逐条一致。

| 类 | 执行 | 通过 | Failure | Error | 跳过 | XML套件耗时 |
| --- | --- | --- | --- | --- | --- | --- |
| study.myconnect.cn.CalculatorTest | 2 | 0 | 1 | 1 | 0 | 0.049秒 |
| study.myconnect.cn.StudentTest | 6 | 6 | 0 | 0 | 0 | 0.001秒 |
| 总计 | 8 | 6 | 1 | 1 | 0 | 见各套件 |

构建结果为 BUILD FAILURE，退出码1，原因是要求保留的测试 Failure/Error；最终轮没有依赖或编译失败。实验观察目标达成，不代表测试全部通过。

## 失败与错误分析

| 记录 | 用例 | 预期与实际 | 分类与确认状态 | 最终轮证据 |
| --- | --- | --- | --- | --- |
| F01 | C01/testadd | 原断言期望5，add(3,3)实际6；AssertionError expected:<5> but was:<6> | 教学指定的不匹配断言，测试预期与加法结果冲突；不是已确认业务缺陷，不擅自修正 | CalculatorTest.java:12；CalculatorTest TXT、XML 的 failure 节点 |
| E01 | C02/testdivide | 原断言期望1，实际无返回值，ArithmeticException: / by zero | 教学指定的未处理异常；在断言比较之前抛出；不属于环境异常；没有另行约定除零返回值，不认定为已确认业务缺陷 | 原Calculator.java:10；CalculatorTest.java:18；TXT、XML 的 error 节点 |
| Q01 | Student消息 | ≤0抛出信息 age should be >=18，但1–17正常false | 消息措辞/规格歧义，待人工核验；不计入确认缺陷 | 原Student.java及原始指导书图片 |

最终轮 XML 中 F01 的类型为 `java.lang.AssertionError`，E01 为 `java.lang.ArithmeticException`。Student 的两个异常用例正确匹配预期类型与完整消息，属于正常通过。异常测试通过并不表示业务方法没有抛异常，而是抛出的异常符合规则。

已确认业务缺陷数为0；这是本次有限测试和教学规格下的分类，不是宣称业务无缺陷。没有修改业务代码，没有把5改为6、没有把除数0改为非零、没有删除或跳过任何用例。

## 证据与复现

最终不可被 Maven clean 清理的证据目录为 `evidence/runs/20261215T191703+0800/`，包含完整 Maven 输出、execution.json，以及：

- `surefire-reports/study.myconnect.cn.CalculatorTest.txt`
- `surefire-reports/study.myconnect.cn.StudentTest.txt`
- `surefire-reports/TEST-study.myconnect.cn.CalculatorTest.xml`
- `surefire-reports/TEST-study.myconnect.cn.StudentTest.xml`

顶层 `maven-test.log` 是最终轮日志副本。`evidence/result-summary.json` 是从归档 XML 解析的汇总；原始 XML 优先于汇总。控制台中文路径和编译提示有编码乱码，原输出未清洗，正确绝对目录另存于 execution.json，异常类型、消息和计数可读并由 XML 交叉核验。

复现：在本目录运行 `./run-tests.ps1` 或 `mvn clean test`。预期退出码1；不要把它当作需要更改期望值的理由。运行前应固定源码哈希，报告中的历史统计不会因复现自动更新。

## Skill 完成检查与限制

- 已按需求列出8条用例和逐条追踪；测试目的清晰，每个 Student 测试独立创建对象。
- 最终只编译2个真实业务源文件、2个本组测试文件；日志与 XML 确认实际执行8条，不使用生成报告代替执行。
- 原5个既有业务文件以及用户补齐的2个lab4文件均已复核未被代理改动。根目录测试副本与实际执行测试源码哈希相同。
- 所有已发生的 Maven 运行均保留，源码缺失时曾转录、用户中途补齐源码、依赖权限问题和校验脚本调整均已披露。
- 未加载覆盖率工具，行/分支/条件/MC/DC/路径覆盖率均未测量，不填写百分比；逻辑上六例涉及三类路径不能替代工具测量。
- 未生成 IDE 截图，未跨 JDK/OS 或对其他组作比较。人工仍需核对指导书原图与用户文件的一致性、异常消息措辞及组间控制变量；如课程要求截图，应在 IDE/终端真实补拍。

新增内容全部位于本组目录，主要文件见 README。详细 Skill 来源、执行方式、人工干预和过程偏差见 skill_usage.md。
