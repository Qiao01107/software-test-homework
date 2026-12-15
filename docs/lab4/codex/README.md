# 实验四：JUnit 错误与异常处理

材料目录：`D:\School\3\up\软测\code\software-testing\docs\lab4\codex`。

测试文件位于项目 `src/test/java/com/example/lab4/`：

- `CodexLab4CalculatorTest.java`：保留指导书的加法断言和除零用例。
- `CodexLab4StudentTest.java`：使用 JUnit 4 ExpectedException，检查六个年龄输入。

测试 package 为 com.example.lab4，与业务类一致。按用户本轮要求调整了原测试包名和类名，使用实验编号 Lab4 区分已有测试，没有覆盖现有 CalculatorTest.java、StudentTest.java。

## 运行方法

JDK 21、Maven；本次实际使用 JDK 21.0.11、Maven 3.9.16。在项目目录执行：

```powershell
Set-Location 'D:\School\3\up\软测\code\software-testing'
mvn clean test "-Dtest=com.example.lab4.CodexLab4CalculatorTest,com.example.lab4.CodexLab4StudentTest"
```

业务类没有 main，通过测试调用其方法。pom 保留原配置，新增 test scope 的 JUnit 4.13.2 和 Vintage 5.12.2。类名以 Test 结尾，符合 Surefire 默认发现规则；-Dtest 将本次统计限定为两个 Codex 类。省略该参数将运行项目其他测试，统计范围会不同。

实测为 8 个测试，6 通过、1 Failure、1 Error、0 跳过。故意保留失败与除零，Maven 退出码为 1、BUILD FAILURE。

## 文件说明

| 文件 | 内容 |
| --- | --- |
| prompt.md | 完整实验提示词和两次用户补充 |
| analysis.md | 源码分析、环境与配置说明、目录调整说明 |
| test_cases.md | 八个测试用例的输入、预期和目的 |
| CodexLab4CalculatorTest.java | 当前实际运行的 Calculator 测试副本 |
| CodexLab4StudentTest.java | 当前实际运行的 Student 测试副本 |
| maven-test.log | 迁移及重命名后完整 Maven 日志 |
| test_report.md | 实测结果、Failure/Error 分析、人工干预记录 |
| evidence/first-run/ | 首次执行的原始日志、XML/文本报告、源码、配置、原测试代码及原文档 |
| evidence/relocated-run/ | 迁移及重命名后的日志、XML/文本报告、测试代码与执行元数据 |
| evidence/pre-relocation-sha256-manifest.json | 迁移前归档文件摘要 |
| evidence/sha256-manifest.json | 当前全部材料文件摘要 |

旧 study.myconnect.cn 测试源码已归档，不再作为活动测试。后续 clean 会重建 target，但两轮证据均独立保存在本目录。未调用 Agent Skills，未修改被测业务源码。
