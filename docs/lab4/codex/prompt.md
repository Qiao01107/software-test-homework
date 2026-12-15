# 本次完整实验提示词

以下保留用户实验提示词的完整文字内容，仅将消息中的转义换行、数字转义和空格实体还原为 Markdown 排版。末尾附执行期间的用户补充。

被测程序：
Calculator.java 和 Student.java。

实验题目：JUnit 单元测试之错误和异常处理。

实验要求：
程序一使用 JUnit 运行 CalculatorTest，观察 Failure 和 Error
两种不同的报错模式。
程序二使用 ExpectedException 类进行异常处理测试。

阶段一：源码分析

1. 阅读 Calculator.java、Student.java 的完整源码和 pom.xml。
2. 确认项目使用的 JDK、JUnit 版本及 Maven 配置。
3. 独立分析两个被测程序的功能、执行逻辑和异常情况。
4. 不参考人工组、ChatGPT 组或 Skills 组的测试代码、
   测试报告及历史结论。
5. 禁止修改、重构、修复被测业务代码。

阶段二：测试分析与用例设计

程序一：Calculator

1. 分析 add(int num1, int num2) 方法。
2. 分析 divide(int num1, int num2) 方法。
3. 按照实验指导书保留原始测试逻辑：

   testadd：
   assertEquals(5, new Calculator().add(3, 3));

   testdivide：
   assertEquals(1, new Calculator().divide(6, 0));

4. 分析两种测试分别产生 Failure 和 Error 的原因。
5. 不允许修改原始预期值，不允许将除数改成非零数
   来消除错误。

程序二：Student

1. 分析 canVote(int age) 方法的执行逻辑。
2. 分析年龄小于等于0、1至17、18及以上三种情况。
3. 重点检查异常触发条件和正常返回条件。
4. 使用 ExpectedException 设计异常测试。
5. 检查异常类型和异常信息是否符合预期。
6. 补充边界测试，包括 -1、0、1、17、18、65。
7. 每个测试用例注明输入、预期结果和测试目的。

阶段三：JUnit 测试代码编写

1. 生成 CalculatorTest.java。
2. 生成 StudentTest.java。
3. 保持原始 package study.myconnect.cn。
4. 使用 JUnit 4，优先使用 4.13.2。
5. StudentTest 必须使用 ExpectedException 类。
6. 不得使用 JUnit 5 的 assertThrows 替代
   ExpectedException。
7. 优先沿用现有 pom.xml 配置。
   如果没有 JUnit 4 依赖，才增加必要的测试依赖，
   并记录配置变更。
8. 只允许新增测试代码、测试文档和必要测试配置，
   不允许修改被测业务程序。

阶段四：执行测试

1. 使用 Maven 实际执行 mvn clean test。
2. 保存完整执行日志。
3. 检查测试发现数量、通过数量、Failure 数量、
   Error 数量和跳过数量。
4. 检查 Maven Surefire 测试报告和 XML 结果。
5. 分析每个测试失败或错误的具体原因。
6. 保留首次运行结果和原始证据。
7. 不得为了追求全部测试通过而修改被测代码、
   测试预期值或删除失败用例。
8. 如果环境无法执行，记录真实原因，不得伪造结果。

预期结果核对：

CalculatorTest：
共2个测试方法。
testadd 应出现 Failure。
testdivide 应出现 Error。

StudentTest：
共6个测试方法。
预期全部通过。

整体预期：
共8个测试方法，6个通过，1个 Failure，
1个 Error。

上述结果仅作为预期核对，必须以实际运行结果为准。

阶段五：实验材料整理

在 docs/lab4/codex/ 中保存：

1. prompt.md
   本次使用的完整提示词。

2. analysis.md
   两个被测程序的源码分析和测试思路。

3. test_cases.md
   测试用例、输入、预期结果及测试目的。

4. CalculatorTest.java
   Calculator 的 JUnit 测试代码。

5. StudentTest.java
   Student 的 JUnit 测试代码。

6. maven-test.log
   Maven 完整执行日志。

7. test_report.md
   测试结果、Failure 和 Error 分析、
   测试执行情况及发现的问题。

8. README.md
   项目运行方法、测试方法和文件说明。

最后总结：

1. Codex 如何分析被测程序。
2. Codex 如何设计测试用例。
3. 是否正确区分 Failure 和 Error。
4. 是否正确使用 ExpectedException。
5. 测试代码实际执行情况。
6. 测试过程中的人工干预情况。

不得伪造测试结果、测试日志或执行记录。

本次为 Codex 普通模式独立测试，
不得调用 Agent Skills。

## 执行期间用户补充（原文）

我现在已经补全，在D:\School\3\up\软测\code\software-testing\src\main\java\com\example\lab4下

## 用户后续目录及命名要求（原文）

应该放在D:\School\3\up\软测\code\software-testing\docs\lab4下，而且你不是会编写java文件吗？这个编写的java文件可以放在D:\School\3\up\软测\code\software-testing\src\test\java\com\example\lab4下，可以命名为codexlab2xxx.java这样
