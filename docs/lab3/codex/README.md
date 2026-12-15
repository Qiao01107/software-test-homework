# 软件测试实验三 · Codex

本组 12/12 通过；全项目 59 项中 56 通过、3 失败、0 错误、0 跳过，Maven 退出码 1。三项失败来自实验一已有测试，首次失败证据已保留。详见 [执行报告](test_report.md)。

## 交付文件

|文件|内容|
|---|---|
|[prompt.md](prompt.md)|原始任务、用户命名澄清与约束|
|[analysis.md](analysis.md)|环境、独立源码分析、MC/DC 配对、CFG、复杂度和路径证明|
|[test_cases.md](test_cases.md)|12 例输入、预期、推导与覆盖目的|
|[Program1Test.java](Program1Test.java)|本组程序1测试源码归档|
|[Program2Test.java](Program2Test.java)|本组程序2测试源码归档|
|[maven-test.log](maven-test.log)|首次实际 mvn clean test 的完整输出|
|[test_report.md](test_report.md)|发现数量、执行结果、失败分析、源码现场变化与人工干预|
|[environment.log](environment.log)|Java 与 Maven 实测版本|
|[execution.json](execution.json)|命令、目录、开始/结束时间和退出码|
|[test-summary.json](test-summary.json)|10 个套件的真实统计|
|[source-verification.json](source-verification.json)|源码及 POM 前后哈希与空白差异核对|
|surefire-reports/|归档现场 XML、文本及 dumpstream；原有 Program1Test 报告存在后续更新，详见执行报告|

可执行测试位于：

- [CodexLab3Program1Test.java](../../../src/test/java/com/example/lab3/CodexLab3Program1Test.java)
- [CodexLab3Program2Test.java](../../../src/test/java/com/example/lab3/CodexLab3Program2Test.java)

归档文件内容与对应可执行文件逐字节相同，类名为用户许可的 CodexLab3Program1Test / CodexLab3Program2Test；JUnit 5 测试类为包级可见。不要将归档重复加入源目录，避免重复类。已有 Program1Test、Program2Test 保持原样；设计时未读取它们。

## 复现

在 software-testing 项目根目录执行：

```powershell
mvn clean test
```

环境要求 JDK 21、Maven；JUnit 5.12.2 等版本取自原 pom.xml。不要将后续运行输出覆盖本目录首次日志。clean 会重建 target/；本目录已保存原始报告，因此首次证据独立于 target/。

如只需复核本组，可另行运行以下命令并保存为新的日志；这不是本次已执行记录，不能替代全项目失败结论：

```powershell
mvn "-Dtest=CodexLab3Program1Test,CodexLab3Program2Test" test
```

本报告的覆盖结论来自源码与路径论证，没有工具测量覆盖率。两份业务源码在会话期间由未知来源增加了空行，助手未修改或回退，哈希差异已公开记录。
