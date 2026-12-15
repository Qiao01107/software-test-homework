# 实验三测试报告（Skills组，execute）

## 1. 目的与范围

程序1 `Program1.Example(int,int,int)`：MC/DC；程序2 `Program2.T(int,int,boolean)`：基本路径和循环重复测试。业务源码只读，不参考其他组结果。规格仅有原题给定算法，不能从本轮通过推断业务需求无误。细节见 analysis.md、test_cases.md、test_review.md。

## 2. 环境与源码基线

Windows 11 amd64；JDK 21.0.11；Maven 3.9.16；JUnit Jupiter 5.12.2；Compiler Plugin 3.13.0；Surefire 3.5.2；Python 3.13.5（证据归档和静态审查）。原pom及环境证据见 `evidence/original-pom.xml`、`evidence/environment.log`。原项目Git HEAD为 `82560cad2bc4a64b17ed3165497bc3d1b65dbcef`，工作区已有其他变更，因此以文件SHA-256为被测基线，不能仅以提交号断言内容。

- Program1 SHA-256：`F3CCF4758A9AD4CC343A48890EB73F19F7D946E51FCE33F35E5AD79F09234D93`
- Program2 SHA-256：`2E95C51D84A8134A16D5A85087F3020ABC35A6BC51FDA6D87C035266FF5FD674`

本组新建独立pom，沿用原JDK/JUnit/Compiler/Surefire版本；sourceDirectory指定逐字节复制的两个原类，testSourceDirectory及testIncludes只选本组两份测试。没有修改原pom、业务代码或其他组测试，没有新增依赖。未固定 Maven 默认resources插件版本，实际日志为3.4.0，今后默认生命周期可能不同。

## 3. 执行结果

状态：已执行。工作目录：`D:\School\3\up\软测\docs\lab3\skills`。

完整命令（两次相同，实际可执行文件绝对路径见各run.json）：

```powershell
mvn -B -ntp -Dstyle.color=never "-Dtest=Program1Test,Program2Test" test
```

| 运行ID | 起止时间（含时区） | Maven退出码 | 发现 / 执行 / 通过 / 断言失败 / 错误 / 跳过 |
| --- | --- | --- | --- |
| 20261215T182548+0800 | 2026-12-15T18:25:48.506891+08:00 → 2026-12-15T18:25:54.121036+08:00 | 0 | 11 / 11 / 11 / 0 / 0 / 0 |
| 20261215T182622+0800 | 2026-12-15T18:26:22.933100+08:00 → 2026-12-15T18:26:25.851197+08:00 | 0 | 11 / 11 / 11 / 0 / 0 / 0 |

每次发现 Program1Test 5条、Program2Test 6条；合计11条独立用例，复跑不把用例数累加为22。Maven日志总时间分别4.232s、1.751s，含构建开销；不是纯测试或模型耗时。

首次Maven退出0且11条通过，外层Python随后因原始日志含本机GBK字符，在UTF-8回显时抛UnicodeDecodeError并退出1。日志/XML/源码哈希当时已归档。修正仅涉及本组run_tests.py：按二进制保留日志，回显时先UTF-8再GB18030解码。复跑外层退出0。首次异常见 `evidence/runner-first-error.txt`；不得把它写成JUnit失败。没有编译、依赖或业务断言失败。

永久证据：每次 `evidence/<运行ID>/` 中保存 run.json、maven-test.log、两个XML和两个TXT测试报告、source-integrity.json。根目录maven-test.log是末次原始字节副本，本机中文路径采用GBK/GB18030解码；不裁剪失败或重写原始输出。

## 4. 覆盖与审查

- 程序1：四个基本条件独立影响义务4/4，条件对及短路说明见analysis.md。覆盖结论来自源码静态证明关联已执行输入，未插桩测量MC/DC。
- 程序2：CFG 10节点12边，V(G)=4；4条可行独立路径，向量秩4，补充两次循环用例2条。基路径覆盖所定义全部CFG边，但不能称为所有路径覆盖。
- 未运行JaCoCo，行/分支覆盖率未测。普通行/分支率也不能替代MC/DC或基本路径证明。
- `audit_design.py`已执行通过，核对条件对、路径、手算期望、全部11条实际返回值、JUnit发现数和原始源码哈希；结果见 `evidence/design-audit.json`。人工审查项与限制见test_review.md。

## 5. 失败与限制

| 记录 | 类别 | 状态/证据 |
| --- | --- | --- |
| TOOL-01 首次日志回显编码异常 | 证据工具/环境适配问题 | 已修正；原始Maven成功证据保留；不计业务缺陷 |
| SPEC-01 缺少独立业务规格 | 规格缺口 | 待人工确认；只能评价给定算法一致性 |

已确认业务缺陷0；没有测试失败需要归为业务缺陷。未检查所有int输入、负数/极值/溢出、所有循环次数，也未取得内部动态路径轨迹。此结果不能外推到完整业务正确性或其他组优劣。

## 6. 复现与变更

在本目录执行 `python -X utf8 run_tests.py`，再执行 `python -X utf8 audit_design.py`。每次生成新的运行目录并保存证据；无需clean，不删除已有文件。直接Maven命令可只运行JUnit，但长期证据归档应使用包装脚本。

所有新增材料在 `docs/lab3/skills/`，包括8项指定交付、test_review.md、design.json、pom.xml、run_tests.py、audit_design.py、baseline与evidence。业务原件前后及副本哈希一致。生成物target仅为工作缓存，不能替代evidence。

Skill 在设计阶段要求规则追踪和固定预期；在覆盖检查中要求短路表、条件对和路径可行性；在报告整理中要求真实执行数、错误分类、原始证据和可复现命令。它不能代替人工确认业务规格、短路MC/DC判定口径及CFG正确性。

最终核验补充：实验原题DOCX的整体SHA-256在执行期间发生变化（非本代理写入，原因未核实），但本次使用的题目正文节选完全相同。业务源码、原pom、三份Skill文件均保持基线哈希。原始基线未覆盖，前后值见 `evidence/assignment-file-change.json`。首次最终校验因此触发AssertionError，按实际差异分类后完成复核；不将这一材料变更归为业务测试失败。
