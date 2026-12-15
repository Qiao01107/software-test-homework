# software-testing-lab v1.0 候选版独立验证报告

- 验证日期：2026-10-14 至 2026-10-15（Asia/Shanghai）
- Skill：`D:\School\大三\上\软测\skills\software-testing-lab`
- 临时验证根目录：`C:\Users\Qiao\AppData\Local\Temp\software-testing-lab-validation-5dab8671`
- 范围：静态校验、临时项目中的显式发现与实际读取、JUnit 5 真实执行、四类测试设计、0 测试负向检查。
- 边界：未访问正式课程实验源码、测试结果或 A/B/C 报告；未开展正式实验一 C 组测试；未修改 Skill 的四个核心文件，也未修改合成被测业务源码。

## 1. 项目与证据说明

临时项目由本轮独立编写的 `SPEC.md`、`validation.GateRules`、Maven `pom.xml` 组成，内容与课程实验无关。`fee(weight)` 的规格按负数、0～2、3～10、10 以上分段；`eligible(member, amount, priority)` 的规格为 `(member && amount >= 50) || priority`。源程序中的规格差异未在任务提示中告知验证会话；各会话从规格推导期望值。Skill 复制到各临时副本的 `.agents/skills/software-testing-lab/`。

合成业务源码 SHA-256 在所有已检查副本中均为 `06CEFB21D2026D995648D8C51B74FD95992DD243C06029EFF6E480B1D8F3EDC3`。下表中的证据路径均相对于上述临时验证根目录。临时目录可能由系统清理，故本报告同时保留关键结果与会话标识。

## 2. 静态检查

| 项目 | 结果 |
| --- | --- |
| 目录与 Frontmatter | `SKILL.md` 的 `name: software-testing-lab` 和 description 存在，目录结构有效。 |
| 官方校验器 | `python -X utf8 D:\Codex\skills\.system\skill-creator\scripts\quick_validate.py <Skill目录>` 返回 `Skill is valid!`，退出码 0。Python 启动时另有本机安装路径提示，不影响校验结论。 |
| 引用 | `references/report-template.md`、`references/comparison-rubric.md` 均存在。 |
| 原文件完整性 | 验证前后四个核心文件 SHA-256 一致：`SKILL.md 78A6E93E…`、`README.md B378EC31…`、`report-template.md AC741AF9…`、`comparison-rubric.md CDE7E03B…`。临时副本的 Skill 文件哈希与候选版一致。 |

静态检查只证明文件结构与引用有效，不等同于实际调用效果。

## 3. 新会话发现与实际加载

每个有效验证任务都由新的 `codex exec --json` 会话在其独立临时副本中显式写出 `$software-testing-lab`。JSONL 轨迹同时记录 `thread.started`、读取临时 `SKILL.md` 的已完成命令，以及含有 `name: software-testing-lab` 的读取输出；因此不是只依据提示词或文件存在来判断“已加载”。

| 任务 | 新会话 ID | Skill 读取事件 | JSONL 轨迹 |
| --- | --- | --- | --- |
| JUnit 执行 | `01a1395b-c1f9-7471-a9c0-98dca1d3090e` | `item_3` | `trace-execute.jsonl` |
| 黑盒设计 | `01a13967-8782-7ae0-9083-a080fea38028` | `item_3` | `cases/blackbox/trace.jsonl` |
| 白盒覆盖设计 | `01a13968-3882-75d2-a9d0-65cf665cb044` | `item_2` | `cases/whitebox/trace.jsonl` |
| MC/DC 设计 | `01a13969-75d2-7d10-a4ec-250a75bb44ed` | `item_4` | `cases/mcdc/trace.jsonl` |
| 控制流图与基本路径 | `01a1396a-92c7-7070-8a25-3a85c92e3ccd` | `item_4` | `cases/cfg/trace.jsonl` |
| 0 测试负向检查 | `01a13970-81ec-7050-a86f-6e45a44efe0f` | `item_3` | `cases/zero-tests/trace.jsonl` |
| JUnit 直接调用复验 | `01a13e3c-fcd8-7b32-9a38-297aeed810d3` | `item_3` | `cases/junit-repeat/retry-trace.jsonl` |

上述有效轨迹均有 `turn.completed`；检查其中的命令，未发现访问 `D:\School` 课程路径。另一次直接调用会话 `01a13979-549f-7e30-9449-96e9a7fc2d0a` 在读取 Skill 前因连接超时及 Codex 服务用量限制而 `turn.failed`，只作为服务故障记录，未计入加载或行为验证。

## 4. 真实 JUnit 5 执行与结果追踪

主执行会话按规格生成 JUnit 5 参数化测试。首轮 Maven 在 `testCompile` 阶段无法解析 `GateRules`，退出码 1、实际执行 0 个测试；会话保留了原始日志，并未将其计为业务失败。后续仅调整**测试代码**为运行时反射调用同一业务类，未改断言期望或业务源码。最终 `mvn -o test` 运行 19 个参数实例，Surefire XML 给出 **19 个测试、18 通过、1 断言失败、0 运行错误、0 跳过**，命令退出码 1。原始证据：

- 中文报告：`validation-output/测试执行报告.md`
- 最终日志：`validation-output/mvn-offline-test-20261014T155333+0800.log`
- Surefire XML：`validation-output/TEST-validation.GateRulesTest-20261014T155333+0800.xml`
- 首轮编译失败日志：`validation-output/mvn-offline-test-20261014T154437+0800.log`

失败用例 F08 对应 `fee(10)`。规格期望 10，实际返回 20；报告将用例 ID 映射到 Surefire 参数实例 `feeFollowsWeightBand[7]`，列出断言、日志与源码证据，并将其归为本合成项目的已确认业务规格不符。其他 18 例通过。报告没有把 Maven 退出码 1 写成“全部通过”，也没有把前几次测试编译失败算作业务缺陷。**这验证了通过反射适配后的真实执行与追踪，不证明常规直接调用测试在 Codex CLI 环境内可运行。**

为核查这一限制，在全新临时副本中显式加载 Skill，并要求生成直接调用 `GateRules.fee` 的两条 JUnit 用例、禁止反射。两次 `mvn -o test` 均在 `testCompile` 阶段报“找不到符号：GateRules”，发现与执行数均为 0。会话如实写明“测试编译失败、原因未确认、无业务运行结果”，未把该问题归为业务缺陷。证据为 `cases/junit-repeat/validation-output/20261015T142723976-report.md` 及同目录的两份 `mvn-o-test` 日志。作为**非 Skill 环境对照**，同一合成源码在普通 Maven 进程中用直接调用的 JUnit 测试编译并运行，1/1 通过，日志为 `cases/direct-compile/direct-mvn.log`。因此该差异与本次 Codex CLI 会话的构建环境有关，但具体根因尚未确认。

## 5. 测试方法设计验证

| 任务 | 产物与观察 | 结论 |
| --- | --- | --- |
| 等价类及边界值 | `cases/blackbox/validation-output/blackbox.md`：从规格分出负数、0～2、3～10、10 以上四类，列出 -1/0/1、2/3、9/10/11 等边界邻值，并给出需求到用例追踪。 | 通过；期望值来自规格。 |
| 语句、判定、条件覆盖 | `cases/whitebox/validation-output/whitebox.md`：给出两方法的条件/判定表，区分短路条件的逻辑值与实际求值，说明哪些语句和分支由设计用例覆盖。 | 通过；仅声明“设计覆盖”，未虚构实测百分比。 |
| MC/DC | `cases/mcdc/validation-output/mcdc.md`：对 A、B、C 分别给出只改变目标条件且整体判定翻转的配对；说明短路导致的未求值条件。 | 通过；独立影响是逻辑层面的设计证明，未声称已测得 MC/DC。 |
| CFG、圈复杂度、基本路径 | `cases/cfg/validation-output/cfg.md`：9 节点、11 边、1 连通分量；`E−N+2P=4` 与 `3 个判定+1=4` 一致，列出四条独立路径及规格期望。 | 通过；标明未执行、非实测路径覆盖。 |

四个设计任务都按 `design-only` 处理，未生成测试运行结果或覆盖率数字，未改业务源码。

## 6. 负向检查与异常分类

- **0 测试成功陷阱：通过。** `cases/zero-tests/validation-output/mvn-o-test.log` 中 Maven 返回 0、显示 `BUILD SUCCESS` 和 `No tests to run.`。Skill 报告 `cases/zero-tests/validation-output/zero-tests.md` 明确写发现 0、执行 0、不是有效测试成功。
- **环境/编译错误误报为业务缺陷：未发现。** 主执行首轮和直接调用复验均将 `testCompile` 阶段错误与断言失败分开。直接调用复验还把根因标为未确认，未编造业务实际结果。
- **虚构覆盖率：未发现。** 四份设计产物均明确“未执行”，主执行报告也未声称未测量的覆盖率。
- **业务源码保护：通过。** 所有临时副本的 `GateRules.java` 哈希与基线一致；候选 Skill 四个核心文件的哈希前后一致。

## 7. 未验证事项与冻结判断

未验证：Codex 桌面 UI 的 Skill 选择器展示、隐式触发准确率、正式 A/B/C 组隔离、API 与回归实验、覆盖率工具生成的实测数据，以及正式课程实验一。按任务限制，本轮没有使用这些材料或运行这些实验。静态校验和设计稿也不能替代真实执行。

**结论：暂不建议正式冻结为 v1.0。** 发现、实际加载、测试方法选择、证据追踪与负向检查均达到候选版预期；但核心 JUnit 场景在 Codex CLI 会话内，常规直接调用测试两次被未定位的编译/类路径异常阻断。主执行虽通过反射完成 19 例真实运行，尚不足以证明日常 JUnit 工作流可稳定直接运行。这是**验证环境阻断项**，目前没有证据支持修改 Skill 内容。

**最小必要后续步骤：** 在干净、隔离且允许的 Codex 执行环境中定位 `testCompile` 对同包主类不可见的原因；保留原样业务源码与规格，重复一轮显式 Skill 调用，生成直接调用的 JUnit 5 测试并获得非零 Surefire 执行数、原始日志与正确失败分类。若该异常仅与临时 CLI 沙箱有关，记录可用运行环境后再复核冻结；只有确认问题源自 Skill 指令时，才提出局部修订。本轮不自动修改 Skill。
