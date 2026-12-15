# 实验四：JUnit 错误与异常处理

本目录位于工作区 `docs/lab4/codex/`，Maven 项目位于工作区 `code/software-testing/`。本次为 Codex 普通模式独立测试，未调用 Agent Skills。

## 运行方法

安装并配置 JDK 21 和 Maven。本次实际使用 JDK 21.0.11、Maven 3.9.16。业务程序是方法类，无 main 入口，通过测试调用 add、divide 和 canVote。

从工作区根目录执行：

```powershell
Set-Location 'code/software-testing'
mvn clean test "-Dtest=study.myconnect.cn.CalculatorTest,study.myconnect.cn.StudentTest"
```

测试源位于项目 `src/test/java/study/myconnect/cn/`。测试 package 保留 study.myconnect.cn，通过 import 调用实际 package 为 com.example.lab4 的业务类。无需更改业务包名。新增依赖仅为 test scope 的 JUnit 4.13.2 和 Vintage 5.12.2，保留原 JUnit Jupiter 及 Maven 插件配置。

本实验故意保留失败断言和除零，预计 Maven 退出码 1、BUILD FAILURE；首次实测为 8 个测试，6 通过、1 Failure、1 Error、0 跳过。命令的 -Dtest 只运行本实验；省略它会执行项目其他实验及后续外部新增的 com.example.lab4 测试，统计范围将不同。本次独立生成的测试始终以 study.myconnect.cn 全限定类名区分。

## 文件说明

| 文件 | 内容 |
| --- | --- |
| prompt.md | 原始实验提示词及用户补充说明 |
| analysis.md | 源码逻辑、环境、依赖变更及测试思路 |
| test_cases.md | 8 个用例的输入、预期、目的和核对结果 |
| CalculatorTest.java | 与 Maven 测试源一致的 2 个测试方法 |
| StudentTest.java | 与 Maven 测试源一致的 6 个测试方法，使用 ExpectedException |
| maven-test.log | 首次 Maven 完整执行日志 |
| test_report.md | 实际结果、失败与异常分析、人工干预说明 |
| evidence/first-run/ | 首次报告 XML/文本、日志、执行元数据、源码和配置快照 |
| evidence/student-source-from-guide.png | 原始指导书中的 Student 源码图片 |

后续自行运行 clean 会重建项目 target，首次证据已独立保存于本目录，不依赖 target 的存续。不要覆盖首次日志或更改原始失败用例以追求全部通过。
