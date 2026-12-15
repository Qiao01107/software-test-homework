# 实验四测试报告

## 实际结果

2026-12-15 19:15:22～19:15:25（Asia/Shanghai），首次实际执行 Maven 测试。Maven 汇总、Surefire 文本与 XML 一致：

| 测试类 | 发现/执行 | 通过 | Failure | Error | 跳过 |
| --- | ---: | ---: | ---: | ---: | ---: |
| study.myconnect.cn.CalculatorTest | 2 | 0 | 1 | 1 | 0 |
| study.myconnect.cn.StudentTest | 6 | 6 | 0 | 0 | 0 |
| 总计 | 8 | 6 | 1 | 1 | 0 |

通过数由测试总数减 Failure、Error、跳过数得到，且逐个核对 XML testcase。两个 Calculator 用例为指导书要求保留的非通过结果；没有为了使构建成功而修正预期、除数、源码或删除测试。

## 执行方式与配置

工作目录：`D:\School\3\up\软测\code\software-testing`。

```powershell
mvn clean test "-Dtest=study.myconnect.cn.CalculatorTest,study.myconnect.cn.StudentTest"
```

实际进程为 mvn.cmd，执行 clean 和 test 生命周期，附加 -Dtest 仅选择本次两个类，避免其他实验影响总数。Java 21.0.11、Maven 3.9.16、compiler 3.13.0、Surefire 3.5.2。原 pom 只有 JUnit Jupiter 5.12.2，新增 junit:junit:4.13.2 和 junit-vintage-engine:5.12.2 两个 test scope 依赖，保留原配置。日志实际显示 JUnitPlatformProvider，JUnit 4 测试由 Vintage 执行。

业务源码编译 7 个文件，测试源码编译 13 个文件；编译数量不等于运行数量。本次只选择并运行上述 8 个测试方法。未读取其他组的测试实现或结果作为依据。

Maven 返回退出码 **1**，日志为 **BUILD FAILURE**，原因为保留的 1 个断言失败和 1 个未预期异常，不是编译或测试发现失败。仅运行了一次 Maven 测试；没有使用忽略失败参数。日志保存后的展示脚本曾因终端 GBK 不能输出替换字符而报 UnicodeEncodeError；该错误发生在 Maven 结束、退出码及报告已保存之后，不是 Maven 测试错误。原始日志以字节保存，中文路径/警告在终端显示可能乱码，未转码或修改日志。

## Failure 与 Error

- `CalculatorTest.testadd`：源码返回 3+3=6，固定断言期待 5。XML 含 `<failure type="java.lang.AssertionError" message="expected:&lt;5&gt; but was:&lt;6&gt;">`；属于预期与实际不一致的 Failure，不表明加法实现算错。
- `CalculatorTest.testdivide`：divide(6,0) 在断言比较前抛出 `java.lang.ArithmeticException: / by zero`。XML 含 `<error type="java.lang.ArithmeticException" message="/ by zero">`；属于未预期异常的 Error。Error 分类不意味着该对象必须继承 Java Error 类。

## Student 与异常处理

6 个测试独立创建 Student。输入 -1、0 时，ExpectedException 先设置 IllegalArgumentException 和 `equalTo("age should be >=18")` 消息匹配器，再调用 canVote；二者均通过，证实异常类型和完整消息符合预期。输入 1、17 正常返回 false，18、65 正常返回 true，均通过。

`ExpectedException.none()` 在 JUnit 4.13.2 中弃用，因此编译输出弃用提示；按实验要求保留此 API，没有换用 assertThrows。异常文案暗示年龄需至少 18，但实际 1～17 返回 false，不抛异常；这一语义差异仅记录，未修复业务代码。

## 原始证据与源码保护

- `maven-test.log`：完整、未改写的首次 Maven stdout/stderr。
- `evidence/first-run/maven-test.log`：首次日志备份。
- `evidence/first-run/surefire-reports/`：首次报告目录原样复制，含两个 XML 和两个文本报告。
- `evidence/first-run/execution.json`：命令、工作目录、时区时间、退出码、业务源码运行前后 SHA-256。
- `evidence/first-run/verified-results.json`：从首次 XML 独立提取的逐例分类，用于核对，不代替原始报告。
- `evidence/first-run/pom-before.xml`、`pom-used.xml`：配置变更前后副本。
- `evidence/first-run/Calculator.java`、`Student.java`：实际被测源码的原样快照。

业务源码前后摘要均一致：Calculator 为 `1e9a785c84ab2db4025b133a3e23c9deceb4d4ed4b8bbd7e76357608cae94759`，Student 为 `2fbb0bea7cc6390baa8be5c1edc06aea9b1793d5fdd97293361bbf1a5b6ae7d8`。文档中测试代码与 Maven 实际编译测试代码已逐字节核对一致。

## 最后总结与人工干预

1. Codex 从完整业务源码、原始指导书和 pom 独立分析控制流、返回值和异常分支；未调用 Agent Skills、子代理或参考其他组结论。
2. Calculator 保留指定原始断言；Student 按非法、未达年龄、达到年龄三个分区选择六个边界及代表值，每例注明输入、结果和目的。
3. 正确区分 Failure 和 Error，并用 Surefire XML 的 failure/error 元素及异常类型验证。
4. 正确使用 JUnit 4 的 @Rule ExpectedException，检查异常类型和完整消息。
5. 首次 Maven 实际运行得到 8 个测试、6 通过、1 Failure、1 Error、0 跳过，与实验预期一致。
6. 人工干预：初始缺少本实验业务源码，Codex 请求确认；用户自行补齐两个文件并提供 com/example/lab4 路径。之后 Codex 完成测试、必要测试依赖、执行与材料整理。最终核对发现外部变动：本次 study/myconnect/cn 测试文件被移除，另有 com/example/lab4 测试文件出现；来源未确认。Codex 未覆盖新增文件，恢复了已实际执行的 study/myconnect/cn 测试版本，重新核对与文档副本一致。检查外部文件发生在独立设计与首次执行之后，未据此设计或改写本次测试。未要求用户手工调整测试预期或运行测试；没有声称全过程零人工干预。
