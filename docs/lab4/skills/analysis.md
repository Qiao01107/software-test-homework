# 实验四：源码分析与测试思路

位置修正后，材料在 `code/software-testing/docs/lab4/skills/`；实际测试在工程 `src/test/java/com/example/lab4/skillslab4CalculatorTest.java` 和 `skillslab4StudentTest.java`，测试包仍为 `study.myconnect.cn`。文件系统路径按用户新要求放置，Java测试包按原实验要求保留，二者不同不妨碍 Maven 编译。独立 pom 的 sourceDirectory 为 `../../../src/main/java`，testSourceDirectory 为 `../../../src/test/java`，testIncludes 仅选取 `com/example/lab4/skillslab4*Test.java`。以下业务分析不变，首次转录及早期执行的过程信息仍保留。

本组为 skills，模式 execute。规则来源是用户本次实验要求及原始指导书 `lab/4_实验四__2024.docx`，不以运行输出反向定义正确结果。

## 源码基线与范围

最初实验四源码未提供，曾按指导书转录并真实执行。用户随后补齐 `code/software-testing/src/main/java/com/example/lab4/Calculator.java` 和 `Student.java`，最终轮直接编译这两个原文件；转录版已经移至 `evidence/transcription-first-run/`，不参与最终编译。最终源码只读，快照在 `evidence/source/user-provided/`，SHA-256 在 `evidence/final-baseline-hashes.json`。

原源码包名是 `com.example.lab4`，测试仍按题意保持 `study.myconnect.cn`，通过 import 引用原类。没有修改源码包名。独立 pom 通过 sourceDirectory 指向现有源码目录，并将编译范围限定为 `com/example/lab4/*.java`，从而排除其他实验及其他组测试。

## Calculator

`add(int num1, int num2)` 直接返回两个 int 的和；3+3=6。按指导书必须断言期望值 5，这条断言故意与算术结果不符，用于观察 Failure，不能将其认定为加法业务缺陷或改成 6。

`divide(int num1, int num2)` 直接执行 Java 整数除法。6/0 在参数表达式求值时抛出 `ArithmeticException: / by zero`，尚未进入 assertEquals 的比较过程。测试没有声明这个异常是预期异常，所以 Surefire 将其记录为 Error。Error 是测试结果类别，此处抛出的是 RuntimeException 的子类，并不是 `java.lang.Error`。

该实验保留原始断言，目标是重现并区分两种报错，不是修复程序。未扩展溢出、一般除法或并发等非要求场景。

## Student

原类有实例字段 `int i = 0`，每次调用首先 `i = age`，随后按顺序判断：

| 需求 | 输入分区 | 预期契约 | 用例 |
| --- | --- | --- | --- |
| S-R1 | age ≤ 0 | IllegalArgumentException，完整消息 `age should be >=18` | S01、S02 |
| S-R2 | 1 ≤ age ≤ 17 | 正常返回 false | S03、S04 |
| S-R3 | age ≥ 18 | 正常返回 true | S05、S06 |

使用等价类与边界值组合：-1 是负数代表，0 是异常区上界，1 是有效区下界，17/18 是投票资格相邻边界，65 是成年区代表。六条独立 @Test 对应六个明确场景，每条创建新的 Student，避免字段 i 在测试之间共享。

异常测试先配置 `ExpectedException` 的类型和消息规则，再且仅调用一次目标方法。不使用 try/catch 吞异常或 assertThrows。`expectMessage(equalTo(...))` 检查完整字符串相等；直接传字符串的 expectMessage 仅检查包含关系，严格性不足。没有抛异常、类型不匹配或信息不匹配都会失败。正常用例不配置异常预期，分别以 assertFalse/assertTrue 验证返回值，任何意外异常均使测试失败。

用户没有在消息中给出异常信息字面值，指导书图片明确给出了该文本，故把指导书中指定的类型和文本作为本次一致性基线。消息“age should be >=18”可能让人误以为 1–17 也应抛异常，但题目明确要求分别检查未成年正常返回区；保留原文并将措辞歧义列为待人工确认，而不是自动修改程序或编造另一条业务规格。

## 验证口径

先验证 JUnit4Provider 确实发现两个测试类，再同时检查完整日志、Surefire TXT 与 XML 的测试条目和计数。通过数按 total-failures-errors-skipped 计算，并逐条核对。行/分支覆盖率未测量；六例涉及三类逻辑路径，不将这一事实报告成工具测得的百分比。
