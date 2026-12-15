# 软件测试实验三 · Skills组

已按 software-testing-lab 的 execute 模式完成。末次运行 `20261215T182622+0800`：JUnit 11条执行、11条通过，失败/错误/跳过均0。程序1 MC/DC义务4/4（静态证明关联实测用例）；程序2环形复杂度4、4条独立路径及2条循环补充。业务源码未修改，哈希证据完整。

- `skill_usage.md`：实际加载证据及Skill作用。
- `analysis.md`：算法预期、条件/短路表、独立影响对、Mermaid控制流图、复杂度和独立路径。
- `test_cases.md`：规则追踪、输入、期望、实际和断言。
- `Program1Test.java`、`Program2Test.java`：JUnit 5测试，包名com.example.lab3。
- `maven-test.log`：末次完整原始Maven日志（GBK/GB18030编码）。
- `test_report.md`：环境、两次执行、问题分类、覆盖口径、限制。
- `test_review.md`：按Skill规范逐项审查。
- `baseline/`：仅两个原始业务类的字节副本。
- `evidence/`：Skill加载文本快照和哈希、原题节选、环境、每次运行元数据/日志/Surefire报告/源码哈希、自审结果。
- `pom.xml`：独立构建配置，沿用原依赖版本，只发现本组测试。

从当前工作区根目录复现：

```powershell
Set-Location 'D:\School\3\up\软测\docs\lab3\skills'
python -X utf8 run_tests.py
python -X utf8 audit_design.py
```

也可在该目录执行 `mvn -B -ntp -Dstyle.color=never "-Dtest=Program1Test,Program2Test" test`。包装脚本额外归档每次运行，禁止把0条测试当作成功。保留每次记录，不运行clean。不要将这两份同名测试覆盖到原项目已有其他组测试上。

本轮无独立业务需求规格，结论限于题目给定算法。行/分支率和内部动态MC/DC轨迹未测。人工需核验短路MC/DC口径、控制流和期望值；如课程要求截图，请人工截取测试源码与终端/JUnit界面。Skill不证明C组优于其他组。

最终核验补充：实验原题DOCX的整体SHA-256在执行期间发生变化（非本代理写入，原因未核实），但本次使用的题目正文节选完全相同。业务源码、原pom、三份Skill文件均保持基线哈希。原始基线未覆盖，前后值见 `evidence/assignment-file-change.json`。首次最终校验因此触发AssertionError，按实际差异分类后完成复核；不将这一材料变更归为业务测试失败。
