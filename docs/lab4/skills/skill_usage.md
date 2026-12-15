# Skill 使用记录

## 位置修正后的执行（最新）

按用户补充要求，材料整体迁至 `code/software-testing/docs/lab4/skills/`；真实 Java 测试迁至工程 `src/test/java/com/example/lab4/`，文件及公开类分别重命名为 `skillslab4CalculatorTest` 和 `skillslab4StudentTest`，仍保留原实验要求的测试包 `study.myconnect.cn`。只改路径、类名和必要构建选择规则，8个场景与原断言不变。

独立 pom 使用工程真实源集，Compiler testIncludes 和 Surefire includes 仅选取本组带前缀的测试，不读取其他组测试内容。执行 `mvn clean test`，运行ID `20261215T192815+0800`，结果8/6/1/1/0，退出码1。完整日志、XML/TXT归档于 evidence/runs 对应目录。业务源码哈希保持不变，根目录新名称副本与真实执行源码一致。

本轮新增人工干预为用户纠正存放目录和命名1次。目录移动首次受权限限制而失败，普通权限尝试没有迁移成功；经工具权限提升后移动成功，随后常规文件编辑与 Maven 执行均成功。另归档了迁移前文档及基线到 `evidence/pre-relocation/`，旧日志中的工作目录和旧类名保持原样，未伪装成新目录下执行。本组未修改业务源码和主工程 pom。

以下为最初加载 Skill、首次三轮执行的历史记录；其中“最终轮”指迁移前阶段，当前最终结论以上述新运行ID为准。

## 来源、版本和实际加载

使用工作区 `D:/School/3/up/软测/skills/software-testing-lab/SKILL.md`。同时完整读取该目录下 `references/report-template.md` 和 `references/comparison-rubric.md`。该 Skill 的 front matter 未声明版本号，不能杜撰语义版本；本次以三个文件的 SHA-256 标识内容版本，见 `evidence/skill-loaded/hashes.json`，实际加载内容快照见同目录三个 Markdown 文件。

实际调用方式是本会话通过 PowerShell `Get-Content -LiteralPath` 完整读取上述三个文件，再由代理逐项执行其工作流；不是调用名为 software-testing-lab 的 Maven 插件或命令。会话第一轮工具输出保留了完整读取结果。归档阶段再次读取并保存带实际时间的 `evidence/skill-loaded/read-verification.log`，该文件记录的是复核读取时间，不冒充首次加载时间。快照本身不能单独证明行为，须结合本会话读取轨迹、测试代码、命令日志和结果验证记录核验。

已检查工作区 `.agents/skills/software-testing-lab/`、Java 工程 `code/software-testing/.agents/skills/software-testing-lab/`，均不存在。当前 Skill 三个要求文件完整。另对备用路径 `D:/School/大三/上/软测/skills/software-testing-lab/` 做存在性检查，结果不存在，未从该位置加载，也未用历史组别产物替代。

## 规范的应用

| Skill 要求 | 本次执行 |
| --- | --- |
| 接收任务确认 lab/group/mode | lab4 / skills / execute |
| 需求→设计→实现→运行→分析→报告 | 对应 analysis、test_cases、两份测试、实际日志、test_report |
| 需求独立于运行结果 | 保留 Calculator 的5和1，Student 按题意及指导书的类型、消息和三类分区设计 |
| 默认只读业务、局部变更 | 用户补齐的业务源码直接读取编译，无编辑；最终源码哈希复核一致 |
| 独立性 | 不读取普通模式组测试、报告、日志或缺陷清单；文件发现时看到其他组文件名，未打开内容；独立源集仅编译本组两个测试 |
| 优先既有框架但服从题目 | 主工程是 JUnit5；题目明确要求 JUnit4，独立 pom 使用4.13.2，不引入 Jupiter 或 Vintage |
| 真实执行且数量大于0 | 运行 mvn clean test，最终发现8条，XML与TXT核对 |
| 分离环境问题与测试失败 | 首次依赖缓存权限错误未执行测试；后续测试结果单独统计 |
| 证据不只放 target | 每轮完整日志、退出码、时间和 Surefire 报告归档到 evidence/runs |
| 不虚构覆盖率或缺陷 | 未测覆盖率；未把教学断言失败认定为业务缺陷 |

## 执行过程和偏差

1. 读取 Skill 和参考规范；检查现有 pom、可用工具与源码文件名。主工程 commit 为 `9a5f07325b1f5b53bccee0958ee85aaede6611a9`，工作区顶层本身不是 Git 仓库。没有查看其他组文件内容。
2. 初始没有实验四 Java 文件，从用户允许的原始指导书提取 Calculator 文本及 Student 图片（`evidence/source/student-original.png`），曾在本组独立目录转录用于首次实验运行。指导书含各组提示词，但本次没有利用其他组测试或报告。最终交付不用转录源，原转录代码保留为历史证据。
3. 建立独立 pom 和8条测试，固定基线哈希。首轮 `20261215T191133+0800` 在读取依赖时因全局 Maven 缓存目录不能写而失败；完整日志保留。
4. 为下载缺少的 Hamcrest 和 Surefire JUnit4 运行器申请工具权限提升，自动审批允许后实际执行第二轮 `20261215T191219+0800`。未安装全局软件包、未修改 Maven settings；依赖写入现有 Maven 缓存。该轮测试了转录版，8/6/1/1/0。
5. 用户随后补充原文件路径，检查到包名为 `com.example.lab4`。测试仍为 `study.myconnect.cn`，仅增加两个 import；独立 pom 的 sourceDirectory 改为真实源码目录、编译 includes 限定 lab4。用户文件与指导书业务逻辑一致，未改变业务源码及原始断言。
6. 第三轮 `20261215T191703+0800` 使用用户提供的原文件重新执行同一命令，结果8/6/1/1/0，作为最终结论。源码、最终测试及 pom 在此次运行前固定新哈希，后续复核不变。
7. XML 解析、TXT和日志核对、交付测试副本逐字哈希比较。`verify-evidence.ps1` 输出 `evidence/result-summary.json`。

最终检查发现主工程 pom 被外部新增 JUnit4/Vintage，本组没有编辑或回退该文件；交付时快照单独归档。该项不影响独立 pom 的运行结论，跨组控制变量仍需人工核验。

过程中的工具问题也如实记录：最初抓取既有业务哈希时用了多一级的相对路径，命令报找不到目录，随后改正并在第一次 Maven 执行前成功保存基线；首次完整性复核因用户刚新增两个 lab4 文件而报告“文件集合变化”，没有证据表明旧文件被改。改为逐个验证原5个文件，同时用最终基线验证新增的2个用户文件。没有把这一校验脚本提示当作业务缺陷。

## 人工干预和对比限制

本次可见会话中用户执行期间补充源码路径1次，并说明已补齐源码。实际文件创建是用户操作，其编辑次数和耗时无法从会话核实。代理未人工修正业务逻辑、未调整断言使其通过；有1次工具权限提升申请（自动审批允许，不等同于用户手工修改测试）。首次在源码缺失时转录业务源的处理是过程偏差，已保留并在最终轮改为直接使用用户原文件。

本次未读取普通模式结果，未进行组间优劣比较，也无法仅凭一个会话证明所有组的环境、时间预算、原始文件和模型设置完全一致。需要人工以其他组冻结源码的哈希独立核对控制变量。
