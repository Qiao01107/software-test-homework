# 实验四 Skills 组

已使用 software-testing-lab 的 execute 模式实际执行 Maven。最终结果：8条测试，6通过、1 Failure、1 Error、0跳过；Maven 退出码1是保留教学失败的结果。

## 运行

需要 JDK21、Maven及可读的原始工程目录，首次运行可能需要下载依赖。PowerShell：

```powershell
Set-Location -LiteralPath 'D:\School\3\up\软测\docs\lab4\skills'
./run-tests.ps1
```

脚本实际执行 `mvn clean test`，为每轮建立独立证据目录，保存完整日志、时间、命令、退出码和 Surefire XML/TXT。预期退出码1。直接运行 `mvn clean test` 也可复现，但不会自动归档，建议使用脚本。不要使用忽略失败、跳过测试或修改断言的参数。

本组 pom 直接编译 `../../../code/software-testing/src/main/java/com/example/lab4/*.java`。业务源仍为 com.example.lab4 包；两个测试均保持 study.myconnect.cn，使用 import。只将本目录复制到别处会导致源码相对路径失效，应保留原工作区结构。本组不修改原工程 pom，也不需要在混有其他组测试的主工程运行；执行期间主工程 pom 出现的外部变化已在报告中记录。

`./verify-evidence.ps1` 复核冻结哈希、交付副本和最新归档结果；会更新 `evidence/result-summary.json`。源码版本改变后若需要新的实验，应新建并记录新基线，不能覆盖原证据来掩盖变化。

## 文件介绍

| 文件/目录 | 内容 |
| --- | --- |
| prompt.md | 本次任务完整文本与用户补充 |
| skill_usage.md | Skill来源、内容版本、实际读取和工作流、干预与偏差 |
| analysis.md | 源码、需求分区、异常契约、设计思路 |
| test_cases.md | 8条用例及需求/方法/实际结果追踪 |
| CalculatorTest.java、StudentTest.java | 按要求放在交付根目录的测试副本，不由此处编译 |
| src/test/java/study/myconnect/cn/ | Maven实际编译执行的两份测试，内容与副本相同 |
| pom.xml | 独立JUnit4依赖与仅lab4源集的构建配置 |
| run-tests.ps1、verify-evidence.ps1 | 执行归档、证据核对脚本 |
| maven-test.log | 最终用户源码轮的完整日志 |
| test_report.md | 环境、各轮结果、Failure/Error诊断及限制 |
| evidence/runs/ | 三轮真实运行日志、元数据及已生成的Surefire报告 |
| evidence/skill-loaded/ | 实际加载Skill和参考规范快照、哈希、复核读取日志 |
| evidence/source/ | 原指导书图片及哈希、原工程pom、最终源码快照和最终pom |
| evidence/transcription-first-run/ | 初期转录源码及对应测试副本，最终不参与编译 |
| evidence/*hashes.json、existing-business-*.json | 前后源码和测试版本核验 |
| evidence/environment.log、result-summary.json | 原始环境信息和从XML提取的结果 |

## Skill 的作用与人工核验

1. Skill 要求先冻结需求、源码与环境，使失败分析有可追踪基线；教学断言失败不会被误报为已确认业务缺陷。
2. 用等价类和边界值把 Student 分为三类，确保 -1、0、1、17、18、65 六个指定输入均形成独立测试。
3. 异常规则同时检查类型和完整信息，四个正常测试检查布尔值，区分预期异常通过与未处理异常 Error。
4. 测试名称、隔离对象、用例追踪、XML交叉检查和原始证据归档提高可审查性；没有更改原始期望值或采用JUnit5替代方案。
5. 执行期间用户有1次补充，提供已补齐的原文件路径；另有1次工具自动审批的权限提升。初期转录和最终切换均已记录，未要求用户修改断言或业务逻辑。
6. 人工仍需核对原指导书图片、真实源码来源、Student消息措辞、课程截图要求以及其他组的独立性/相同控制变量。本次不提供未经实测的覆盖率或组间优劣结论。
