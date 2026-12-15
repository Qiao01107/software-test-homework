# Skill 实际使用记录

- lab_id=lab3；group_id=skills（C 组）；task_mode=execute。
- 本次先通过终端 Get-Content -Raw 实际加载以下三个文件（会话工具输出 chunk `8b362b`，不是只确认文件存在）：
  - `skills/software-testing-lab/SKILL.md`
  - `skills/software-testing-lab/references/report-template.md`
  - `skills/software-testing-lab/references/comparison-rubric.md`
- 三份内容完整，没有触发备用目录 `D:\School\大三\上\软测\skills\software-testing-lab` 的回退条件。实际加载文本副本保存在 `evidence/skill-loaded/`，原始路径及 SHA-256 见 `evidence/baseline-hashes.json`。
- 只查看原始 lab3 两个业务类、原 pom 和实验原题。目录清单显示已有其他组测试，未读取其代码、报告或执行结果。读取实验 docx 时发现后部含分组提示词，只有任务指令，没有利用其他组结果；随后仅保留题目正文节选。已有组共处一个父目录，不能声称物理隔离或严格盲测；本轮使用独立构建目录隔离测试发现及输出。

## 规则落实

| Skill 规则 | 本次操作与证据 |
| --- | --- |
| execute 必须真实运行 | 两次 Maven test，各 11 条；完整原始日志、run.json、Surefire XML 保存在 evidence/运行ID/ |
| 不修改业务代码 | 原始字节复制到 baseline；运行前后及被测副本 SHA-256 相同，见 source-integrity.json |
| 从任务建立测试预期 | 原题以源码算法为测试对象，先推导算式和固定期望值，再调用方法；没有用 actual 生成 expected |
| 不编造业务规格 | 缺少外部需求规格，只判断算法一致性和结构覆盖，不认定业务无缺陷 |
| 短路求值要区分 | analysis.md 同时给出逻辑真值和实际求值的静态预测，SKIP 不计为求值 |
| MC/DC/路径不能用普通分支率代替 | 四组条件对、CFG、E-N+2、路径新增边与有理数矩阵秩；不填写未测 JaCoCo 指标 |
| 永久保留证据 | 原始日志/XML/TXT 复制到 evidence，不依赖 target；保留首次脚本编码异常 |
| 按报告模板交付并审查 | test_cases.md 逐条追踪，test_review.md 审查，test_report.md 记录真实结果及限制 |

Skill 的作用是约束测试设计、覆盖证明、结果分类和报告证据链；JUnit 执行断言，Maven 负责构建，审查脚本核对数据。Skill 不提供题目答案，不保证全通过，也不能证明比其他组更优。

人工核验：确认教师采用的短路 MC/DC 口径、CFG 节点划分与路径可行性、算法是否符合未提供的独立业务需求，以及报告和日志的对应关系。没有生成或声称取得截图；若课程要求，请人工截取 JUnit 测试源码和 Maven 输出。
