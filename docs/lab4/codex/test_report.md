# 实验四测试报告

## 实际结果

按用户补充要求，材料迁入项目 `docs/lab4/codex/`，当前测试位于 `src/test/java/com/example/lab4/`，package 为 com.example.lab4，类名带 CodexLab4 前缀，未覆盖已有测试。业务源码未修改。

迁移及重命名后于 2026-12-15 19:27:44～19:27:47（Asia/Shanghai）实际再次执行：

```powershell
mvn clean test "-Dtest=com.example.lab4.CodexLab4CalculatorTest,com.example.lab4.CodexLab4StudentTest"
```

| 测试类 | 执行 | 通过 | Failure | Error | 跳过 |
| --- | ---: | ---: | ---: | ---: | ---: |
| CodexLab4CalculatorTest | 2 | 0 | 1 | 1 | 0 |
| CodexLab4StudentTest | 6 | 6 | 0 | 0 | 0 |
| 总计 | 8 | 6 | 1 | 1 | 0 |

Maven 汇总、Surefire 文本及 XML 已逐例核对一致。退出码为 1、BUILD FAILURE，原因是实验要求保留的失败和错误，不是编译失败或未发现测试。仅选择两个 Codex 类，不将其他实验和已有同类测试纳入统计。

## Failure 与 Error

- testadd：add(3,3) 返回 6，固定 assertEquals 预期 5。XML 为 failure，类型 java.lang.AssertionError，消息 expected:<5> but was:<6>。这是断言预期不符，不代表加法实现算错。
- testdivide：divide(6,0) 求值时抛出 java.lang.ArithmeticException，消息 / by zero，断言尚未比较。XML 为 error，属于未预期异常。JUnit Error 分类不要求异常对象继承 Java Error。

未更改预期值、除数、被测实现，也未删除失败用例。

## Student 与异常处理

- -1、0：使用 @Rule ExpectedException，先设置 IllegalArgumentException 和 expectMessage(equalTo("age should be >=18"))，再调用方法；同时验证类型和完整消息，均通过。
- 1、17：正常返回 false，均通过。
- 18、65：正常返回 true，均通过。

各测试创建新的 Student，并注明输入、预期和目的。ExpectedException.none() 的弃用提示符合 JUnit 4.13.2 现状，按实验要求保留，未改用 assertThrows。异常文案与触发条件有语义差异：文案要求年龄至少 18，但源码只有 age<=0 抛异常，1～17 正常返回 false。仅记录，未修改实现。

## 环境与配置

实际环境为 JDK 21.0.11、Maven 3.9.16、compiler-plugin 3.13.0、Surefire 3.5.2。原项目只有 Jupiter 5.12.2；增加 test scope 的 junit:junit:4.13.2 与 junit-vintage-engine:5.12.2，以便现有 JUnit Platform provider 发现 JUnit 4 测试。保留原有依赖、插件和 Java 21 编译目标。配置前后副本见 evidence/first-run/pom-before.xml 与 pom-used.xml。

## 两轮执行与原始证据

首次执行于 19:15:22～19:15:25，使用 study.myconnect.cn.CalculatorTest 和 StudentTest，结果同为 8 个测试、6 通过、1 Failure、1 Error、0 跳过。首次完整日志及 Surefire XML/文本报告保存在 evidence/first-run/，未被本次 clean 覆盖；原测试源和文档也在该目录归档。

迁移及重命名后的证据保存在 evidence/relocated-run/，含 execution.json（命令、工作目录、时间、退出码、业务源码前后摘要）、完整日志、两个 XML 和两个文本报告、测试代码及逐例分类。顶层 maven-test.log 与迁移后日志逐字节一致。

两轮执行的业务源码 SHA-256 均一致：Calculator 为 1e9a785c84ab2db4025b133a3e23c9deceb4d4ed4b8bbd7e76357608cae94759，Student 为 2fbb0bea7cc6390baa8be5c1edc06aea9b1793d5fdd97293361bbf1a5b6ae7d8。当前测试源与本目录两个 CodexLab4 测试副本逐字节一致。

首次 Maven 完成后的日志展示脚本曾发生终端 GBK UnicodeEncodeError，不影响此前已保存的 Maven 日志、退出码和报告。首次日志原样保留，部分中文路径和警告显示可能乱码。本次目录迁移的普通沙箱写入被拒绝，已在获得工具权限后完成；没有因此伪造或省略执行结果。

## 最后总结与人工干预

1. Codex 完整读取实际业务源码与 pom，独立分析条件、返回及异常。未调用 Agent Skills 或子代理；设计与首次执行未参考其他组测试或结论。
2. Calculator 保留指导书的两条断言，Student 使用三个年龄分区及 -1、0、1、17、18、65 六个边界或代表输入。
3. 用 Surefire XML 的 failure/error 元素正确区分断言失败与未预期异常。
4. 正确使用 JUnit 4 ExpectedException，同时检查异常类型与完整消息。
5. 两次实际 Maven 运行均符合实验预期，保留非零退出码和完整证据。
6. 人工干预：用户补齐缺失业务源码，随后指定项目内材料目录及测试目录、提出独立命名。首次执行后的完整性检查还发现外部测试变动，Codex 在设计及执行完成后读取新出现的文件以确认变动，未据此设计或改写用例；保留外部文件。本轮只调整自身测试的 package、类名与位置并再次执行，没有覆盖现有 CalculatorTest.java、StudentTest.java。
