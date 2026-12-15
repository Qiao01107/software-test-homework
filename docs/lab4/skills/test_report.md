# 实验四：JUnit 单元测试之错误和异常处理

## 最新结果

使用 software-testing-lab 的 execute 模式，位置修正后从工程内 `docs/lab4/skills/` 实际运行 `mvn clean test`。业务代码未修改，原始断言未修改，无测试删除或跳过。

| 类 | 测试数 | 通过 | Failure | Error | 跳过 | XML套件耗时 |
| --- | --- | --- | --- | --- | --- | --- |
| study.myconnect.cn.skillslab4CalculatorTest | 2 | 0 | 1 | 1 | 0 | 0.043秒 |
| study.myconnect.cn.skillslab4StudentTest | 6 | 6 | 0 | 0 | 0 | 0.001秒 |
| 合计 | 8 | 6 | 1 | 1 | 0 | 见各套件 |

最终Maven退出码1，BUILD FAILURE来自题目要求保留的两条测试结果；最终轮没有依赖或编译失败。实验观察目标达成，不意味着测试全部通过。

## 文件、环境与版本

真实测试源码为工程 `src/test/java/com/example/lab4/skillslab4CalculatorTest.java` 和 `skillslab4StudentTest.java`。类名加skillslab4前缀，测试包仍为原题要求的study.myconnect.cn，通过import引用原com.example.lab4业务类。测试文件路径与包名不同是本次同时遵守目录新要求和包名原要求的选择，Maven已实际编译验证。

直接编译用户提供的工程 `src/main/java/com/example/lab4/Calculator.java` 和 `Student.java`。独立pom的sourceDirectory指向../../../src/main/java，testSourceDirectory指向../../../src/test/java，编译和运行都限定本实验及本组测试；没有读取其他组测试或报告内容，也没有修改主工程pom。

Windows11、Oracle JDK21.0.11、Maven3.9.16、JUnit4.13.2、Hamcrest Core1.3、Compiler3.13.0、Surefire3.5.2，实际JUnit4Provider。原环境输出在evidence/environment.log。ExpectedException.none()存在弃用提示，因题目明确指定该类而保留，不用JUnit5 assertThrows替代。

Calculator SHA-256：1E9A785C84AB2DB4025B133A3E23C9DECEB4D4ED4B8BBD7E76357608CAE94759。

Student SHA-256：2FBB0BEA7CC6390BAA8BE5C1EDC06AEA9B1793D5FDD97293361BBF1A5B6AE7D8。

源码和最终测试/pom的执行前基线在evidence/final-baseline-hashes.json；执行后核验通过，见evidence/final-verification.log和result-summary.json。主工程pom在早期执行期间出现外部JUnit4/Vintage依赖变更，已保留早期及观察时快照；本组独立pom未依赖该改动。

## 全部真实运行记录

| 运行ID | 2026-12-15时间（UTC+08:00） | 执行对象与状态 | 执行/通过/Failure/Error/跳过 | 退出码 |
| --- | --- | --- | --- | --- |
| 20261215T191133+0800 | 19:11:33.971–19:11:35.503 | 转录版；依赖缓存权限错误，未进入测试 | 0；其他项不适用 | 1 |
| 20261215T191219+0800 | 19:12:19.861–19:12:26.447 | 转录版；真实执行 | 8/6/1/1/0 | 1 |
| 20261215T191703+0800 | 19:17:03.045–19:17:06.088 | 用户补齐原源码；迁移前基线 | 8/6/1/1/0 | 1 |
| 20261215T192815+0800 | 19:28:15.862–19:28:18.565 | 同一用户源码；新目录及前缀类名，最终轮 | 8/6/1/1/0 | 1 |

每轮命令均为mvn clean test，原始命令、实际工作目录、起止时间及退出码在evidence/runs/<ID>/execution.json。前3轮工作目录是工作区顶层docs/lab4/skills；第4轮是D:/School/3/up/软测/code/software-testing/docs/lab4/skills。历史日志保留原路径和原类名，不重新编写。最终轮Maven总时间1.517秒，不代表纯测试耗时。

首次权限问题不计入JUnit Error。第二轮权限提升后下载缺少的Hamcrest和JUnit4运行器，再真正执行。中途用户补充源码，最终使用其原文件而非转录源；位置修正后又重跑一次。目录移动遇到权限限制，经工具权限提升完成，未丢失旧证据。

## 用例和异常核对

8条用例与需求映射见test_cases.md，设计依据见analysis.md。Student六个输入分别覆盖负年龄、零边界、有效下界、未成年上界、成年下界及成年代表值。每例使用新对象，两个异常测试先声明ExpectedException类型和expectMessage(equalTo(完整消息))，再调用方法；四个正常测试以assertFalse/assertTrue验证结果。

| 记录 | 具体实际结果 | 原因及分类 | 最终轮证据 |
| --- | --- | --- | --- |
| C01/testadd | AssertionError: expected:<5> but was:<6> | add(3,3)正确求和为6，指导书故意断言5，以观察Failure。不是已确认加法业务缺陷，不改期望值 | skillslab4CalculatorTest.java:12；Calculator套件XML的failure节点 |
| C02/testdivide | ArithmeticException: / by zero，无返回值 | 6/0在assertEquals参数求值时抛出，尚未比较期望1。未处理异常被记为Error，不是环境错误，也不是java.lang.Error | 原Calculator.java:10；skillslab4CalculatorTest.java:18；XML的error节点 |
| S01/S02 | IllegalArgumentException且消息严格等于age should be >=18 | -1与0按题目/指导书契约正确抛出，匹配预期异常因此通过 | Student XML中negativeAgeThrows、zeroAgeThrows |
| S03–S06 | 1/17返回false，18/65返回true | 四个正常场景断言全部通过，无意外异常 | Student XML其余四个testcase |

Student消息提示“age should be >=18”，与1–17正常返回false的行为存在措辞歧义；指导书和用户原程序一致，本次按指定契约验证，保留消息并列为待人工确认。已确认业务缺陷数为0，不能由此推断程序不存在其他问题。

## 证据与完成检查

最新永久证据在evidence/runs/20261215T192815+0800/：

- maven-test.log：完整标准输出和错误输出；顶层同名日志是其副本。
- execution.json：完整命令、工作目录、时间和真实退出码。
- surefire-reports/TEST-study.myconnect.cn.skillslab4CalculatorTest.xml及对应TXT。
- surefire-reports/TEST-study.myconnect.cn.skillslab4StudentTest.xml及对应TXT。

已核对XML套件属性、8个testcase节点、TXT和日志：2个目标类、8条实际测试、0跳过；通过数按8−1−1−0计算为6，并与六条Student条目相符。Java提交副本和真实执行源码一致，业务源码哈希保持不变。

原始日志的部分中文路径存在编码乱码，未篡改输出；正确工作目录另存在execution.json，结果由XML和TXT交叉核验。未测行/分支/条件/MC/DC/路径覆盖率，未生成截图，不编造百分比或执行证据。人工仍需核对指导书原图、异常消息的业务含义、截图要求和跨组控制变量。

复现请按README在本目录运行./run-tests.ps1；所有历史记录、Skill加载证据和迁移前报告均已保留。仅本组测试路径/类名、独立构建配置及材料发生变动，不修改被测业务代码或其他组产物。
