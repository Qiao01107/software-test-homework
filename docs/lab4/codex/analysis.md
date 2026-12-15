# 实验四源码分析与测试思路

## 独立分析范围与当前限制

未调用 Agent Skills、子代理，设计和首次执行期间未读取人工组、ChatGPT 组、Skills 组的测试代码、报告或历史结论。分析依据为用户提示、现有 Maven 配置与原始指导书 `lab/4_实验四__2024.docx` 的被测源码部分。首次执行后的完整性检查发现测试目录外部变动，读取了新出现的两个测试文件以确认变动，未用于设计或改写本次用例；详见 test_report.md 人工干预说明。

递归检索（包括隐藏和忽略文件）未找到 Student.java。现有业务目录中只有 `com.example.lab1.Calculator`（只有带条件的 add）和 `com.example.lab2.Calculator`（只有 Example），均不是本实验的 `study.myconnect.cn.Calculator`。未替换或修改这些文件。指导书提供 Calculator 源码文本与 Student 源码图片；后者原始图片保存于 evidence/student-source-from-guide.png。Student 图片未显示 package 行，用户要求测试保留 `study.myconnect.cn`。

之后用户补齐并指定 `code/software-testing/src/main/java/com/example/lab4/`，已完整读取其中 Calculator.java 和 Student.java，确认逻辑与指导书一致。业务文件实际 package 为 com.example.lab4；首次测试保留 study.myconnect.cn 并导入实际业务类。用户后续要求调整目录及命名后，当前测试改为 com.example.lab4.CodexLab4CalculatorTest 和 com.example.lab4.CodexLab4StudentTest，与业务类同包；仅更改测试 package 和类名，未更改断言、输入或业务实现。未修改业务源码或用替身类替代。首次运行前后 SHA-256 一致，原始业务源码副本和摘要见 evidence/first-run/。

## Maven 与 JDK

读取的配置：`code/software-testing/pom.xml`。

- 编译目标：`maven.compiler.release=21`，编码 UTF-8。
- 已有依赖：JUnit Jupiter 5.12.2，test scope；无 JUnit 4。
- 编译插件：maven-compiler-plugin 3.13.0。
- 测试插件：maven-surefire-plugin 3.5.2。
- `mvn -version` 实际输出：Apache Maven 3.9.16；Oracle Java 21.0.11，运行目录 `D:\CodeTools\Java\jdk-21.0.11`；Windows 11 amd64。

实际最小测试配置：保留现有配置，增加 test scope 的 junit:junit:4.13.2 和 JUnit Vintage 引擎 5.12.2（与 Jupiter 同版本），使 Surefire 的 JUnit Platform provider 能发现 JUnit 4 测试；仅增加 junit 依赖不能保证这八个测试被发现。未更改编译目标或原有依赖版本。修改前后的 pom 已保存于 evidence/first-run/pom-before.xml 和 pom-used.xml。实际运行通过 -Dtest 限定本次两个测试类，不读取或运行其他组的测试来作分析参考。

## Calculator

指导书 add 直接返回两个 int 的和。add(3,3) 实际值为 6；指导书要求 assertEquals(5, ...) 保持不变，因此产生断言失败（Failure）。这里是实验有意设置的预期不符，不能据此判定加法实现错误。一般 int 加法溢出会回绕，但本次固定输入不涉及溢出。

divide 直接执行 int 除法 num1/num2；一般非零整数除法向零截断。divide(6,0) 在求值 assertEquals 的实参时抛出 ArithmeticException，断言尚未比较。未声明为预期的异常会被 Surefire 计为 Error。不会为消除此 Error 改除数或捕获该异常。

Failure 与 Error 是测试结果分类，不对应 Java 的 Exception 与 Error 类型继承关系：AssertionError 在此记为 Failure，ArithmeticException 记为 Error。最终以 Surefire XML 中的 failure/error 元素验证分类。

## Student

指导书源码有实例字段 `int i=0`，每次 canVote(age) 首先执行 `i=age`。若 i<=0，立即抛出 IllegalArgumentException，信息恰为 `age should be >=18`；否则检查 i<18，满足则返回 false，不满足返回 true。异常分支没有正常返回值。

按分区及边界选择 -1、0、1、17、18、65，每个独立测试均创建新的 Student。-1 和 0 使用公开的 @Rule ExpectedException：先声明异常类型和完整消息匹配器，再调用被测方法。使用 expectMessage(equalTo(...)) 校验完整消息，避免字符串重载仅做包含匹配。未抛异常、异常类型不匹配或消息不匹配都会使测试失败。其余四例检查正常返回，未预期的异常会直接使测试报错。

JUnit 4.13.2 对 ExpectedException.none() 的弃用提示是可预期的；实验明确要求使用该规则，因此不改用 assertThrows。

发现的问题：异常文案暗示所有小于 18 的年龄均非法，实际只有小于等于 0 才抛异常，1～17 正常返回 false。记录这一语义差异，不修改业务实现。

## 目录及命名调整后的验证

材料已迁入项目 docs/lab4/codex/，测试位于 src/test/java/com/example/lab4/。本实验编号为 4，因此使用 CodexLab4CalculatorTest.java、CodexLab4StudentTest.java，与已有 CalculatorTest.java、StudentTest.java 区分。用户本轮目录要求优先于最初保留测试包名的要求。首次 study.myconnect.cn 版本已归档，不再在测试源目录重复保留。迁移后实际再次运行 mvn clean test 并用 -Dtest 指定两个 Codex 类，仍为 8 个测试、6 通过、1 Failure、1 Error、0 跳过。首次与迁移后记录独立保存，当前完整日志对应迁移后运行。
