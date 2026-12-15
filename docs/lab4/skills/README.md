# 实验四 Skills 组

材料位于工程内 `docs/lab4/skills/`，实际编写并执行的 Java 测试位于工程 `src/test/java/com/example/lab4/`：

- `skillslab4CalculatorTest.java`
- `skillslab4StudentTest.java`

两个文件的公开类名与文件名相同。测试仍保留原要求的 `package study.myconnect.cn`，通过 import 调用 `com.example.lab4` 原业务类；目录位置按用户最新要求放置。根目录同名 Java 文件是提交材料副本，与实际执行源码内容一致。

## 运行

需要 JDK21、Maven，首次执行可能需要下载依赖。在 PowerShell 中运行：

```powershell
Set-Location -LiteralPath 'D:\School\3\up\软测\code\software-testing\docs\lab4\skills'
./run-tests.ps1
```

脚本实际执行 `mvn clean test`，保存完整日志、命令、时间、退出码和 Surefire XML/TXT 到独立运行目录。也可以在本目录直接执行 `mvn clean test`，但不会自动归档。运行时使用本目录的独立 pom，直接编译工程原业务文件，并通过 testIncludes 和 Surefire includes 只选取两份 skillslab4 测试，避免运行其他组测试。

最新运行ID `20261215T192815+0800`：8测试，6通过、1 Failure、1 Error、0跳过，Maven退出码1。失败是要求保留的教学结果，不应修改断言消除它。`./verify-evidence.ps1` 可重新核对源码/测试基线、提交副本和最新归档XML统计。

## 文件介绍

| 文件/目录 | 内容 |
| --- | --- |
| prompt.md | 完整实验任务及两次用户补充 |
| skill_usage.md | Skill来源、版本哈希、加载证据、执行与人工干预记录 |
| analysis.md | 被测程序与异常契约分析 |
| test_cases.md | 8条用例的输入、预期、目的及实际结果 |
| skillslab4CalculatorTest.java、skillslab4StudentTest.java | 测试提交副本；Maven编译工程src/test内同名文件 |
| pom.xml | 独立JUnit4.13.2依赖和本组源集选择 |
| run-tests.ps1、verify-evidence.ps1 | 真实执行归档与证据复核 |
| maven-test.log | 位置修正后最新轮的完整Maven日志 |
| test_report.md | 最新结果、历史轮次、Failure/Error分析 |
| evidence/runs/ | 全部四轮实际执行日志、元数据及已生成的Surefire报告 |
| evidence/pre-relocation/ | 迁移前的报告、配置、脚本和结果基线 |
| evidence/skill-loaded/ | 实际读取的Skill/规范快照、哈希、读取复核记录 |
| evidence/source/ | 原指导书图片、用户提供源码快照、构建配置证据 |
| evidence/transcription-first-run/ | 初期转录版及对应测试，最终不编译 |
| evidence/result-summary.json、final-verification.log | 最新XML解析和哈希核验结果 |

历史日志中的旧路径、旧测试类名保持原样，它们反映各轮当时的真实环境。迁移前材料不再作为当前运行说明。

## Skill作用和人工核验

1. Skill要求先固定需求与版本，区分教学失败、测试问题和业务缺陷。
2. 等价类与边界值覆盖-1、0、1、17、18、65六个场景，不遗漏关键边界。
3. ExpectedException同时检查类型和完整消息，正常路径检查返回值。
4. 用例追踪、对象隔离、真实执行及XML交叉核对使代码与报告可审查。
5. 用户执行期间有两次补充：提供源码、纠正存放位置和命名；工具权限提升另有两次，均已记录。未修改业务逻辑或原始测试预期。
6. 人工仍需核对原指导书与源码来源、Student异常消息措辞、课程截图要求和组间控制变量。未测量覆盖率，不填百分比，也不做组间优劣推断。
