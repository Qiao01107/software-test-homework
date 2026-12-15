# 本次完整提示词

以下保留本次任务文本，Markdown 转义和换行作可读性还原；后续补充单独记录。

请使用 software-testing-lab Skill 完成软件测试实验四。

首先读取：

skills/software-testing-lab/SKILL.md

skills/software-testing-lab/references/report-template.md

skills/software-testing-lab/references/comparison-rubric.md

如果当前项目中的 Skill 不完整，再检查：

D:\School\大三\上\软测\skills\software-testing-lab\

同时检查项目内 .agents/skills/software-testing-lab/。

按照 SKILL.md 规定使用 execute 模式执行，
不要只总结 Skill 内容。

实验要求：

实验题目：JUnit 单元测试之错误和异常处理。

程序一：Calculator

1. 分析 Calculator.java 的 add 和 divide 方法。
2. 按照实验指导书生成 CalculatorTest。
3. 保留原始测试断言：
   assertEquals(5, new Calculator().add(3, 3));
   assertEquals(1, new Calculator().divide(6, 0));
4. 分析 Failure 和 Error 的产生原因。
5. 不得修改原始测试预期值来消除失败。

程序二：Student

1. 分析 Student.java 中 canVote(int age) 方法。
2. 检查年龄小于等于0、1至17、18及以上的执行情况。
3. 使用 JUnit 4 的 ExpectedException 类。
4. 检查异常类型和异常信息。
5. 设计 -1、0、1、17、18、65 六个测试场景。
6. 检查异常处理和正常返回结果是否正确。

测试实现要求：

1. 分别生成 CalculatorTest.java 和 StudentTest.java。
2. 保持 package study.myconnect.cn。
3. 使用 JUnit 4，优先采用 4.13.2。
4. 不得使用 JUnit 5 的 assertThrows 替代 ExpectedException。
5. 检查 pom.xml，必要时添加测试依赖。
6. 不允许修改被测业务代码。

执行要求：

1. 使用 Maven 实际执行 mvn clean test。
2. 保存完整执行日志。
3. 检查 Surefire 测试报告和 XML 文件。
4. 记录测试总数、通过数、Failure 数、Error 数和跳过数。
5. 对失败和错误进行原因分析。
6. 按 Skill 规范检查测试用例设计和执行结果。
7. 不得为了让测试全部通过而修改原始程序、测试预期值或删除测试用例。
8. 不得虚构执行记录、测试结果和覆盖率数据。

预期结果核对：

CalculatorTest：
2个测试，预期1个 Failure、1个 Error。

StudentTest：
6个测试，预期全部通过。

整体预期：
8个测试，6个通过、1个 Failure、1个 Error。

以实际执行结果为准。

材料保存在 docs/lab4/skills/，至少输出：

1. prompt.md
   本次完整提示词。
2. skill_usage.md
   Skill 来源、版本、实际调用方式、使用的规范及执行过程。
3. analysis.md
   被测程序源码分析和测试思路。
4. test_cases.md
   测试用例及预期结果。
5. CalculatorTest.java
   Calculator 测试代码。
6. StudentTest.java
   Student 测试代码。
7. maven-test.log
   Maven 实际执行日志。
8. test_report.md
   测试结果和问题分析。
9. README.md
   项目运行说明和文件介绍。

最后总结：

1. Skill 如何指导测试分析。
2. Skill 如何帮助设计测试用例。
3. Skill 如何检查异常处理。
4. Skill 对测试代码质量和测试规范的影响。
5. Skill 执行过程中是否需要人工干预。
6. 哪些结果仍需要人工核验。

本组必须独立执行，不得读取、复制或参考 Codex 普通模式组的测试代码和测试报告。

禁止修改被测业务代码。

必须保留完整执行记录和证据。

## 执行中的用户补充（原文）

**本次的 Calculator.java 和 Student.java 不在现有源码目录中。原始实验指导书包含两者源码，但你要求只新增测试及文档、不得新增业务程序。请提供这两个 Java 文件的路径，或明确授权按指导书原样补齐缺失源码。**

我现在已经补全，在D:\School\3\up\软测\code\software-testing\src\main\java\com\example\lab4下

## 会话级约束

同时遵守用户提供的 AGENTS.md：先分析与声明假设、最小实现、局部变更、目标驱动验证、避免未经授权的危险操作。最终仅新增本组产物和必要测试配置，不修改用户补齐的业务代码。

## 用户纠正存放位置及命名（原文）

应该放在D:\School\3\up\软测\code\software-testing\docs\lab4下，而且你不是会编写java文件吗？这个编写的java文件可以放在D:\School\3\up\软测\code\software-testing\src\test\java\com\example\lab4下，可以命名为skillslab4xxx.java这样
