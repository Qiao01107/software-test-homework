# software-testing-lab：通用软件测试课程 Skill

用于一门课中的多个实验（Lab1、Lab2、Lab3……），不包含任何具体实验的答案。此目录可作为本地统一维护的原始 Skill；普通 `skills` 目录不等同于 Codex 自动发现目录。

## 安装到 Codex 项目
仅在 C 组独立工作副本中，将目录 `software-testing-lab` 复制到 Codex 可发现的项目位置：

```text
<project-root>/.agents/skills/software-testing-lab/SKILL.md
<project-root>/.agents/skills/software-testing-lab/references/report-template.md
<project-root>/.agents/skills/software-testing-lab/references/comparison-rubric.md
```

复制后检查当前工作目录至项目根目录的 `.agents/skills`，以及用户级 `$HOME/.agents/skills` 等其他可发现位置，避免同名 Skill 或跨组安装造成混淆。重新打开 Codex 会话；若新 Skill 未显示，再重启 Codex。通过 `/skills` 或 Skill 选择器确认可被发现，再在 C 组任务中显式写 `$software-testing-lab`，说明实验编号、源码、业务需求及约束。留存实际运行轨迹中加载 `SKILL.md` 的证据；仅在提示词里写出名称，不能证明已加载。

区分三个状态：**文件存在**是磁盘上有 `SKILL.md`；**可被发现**是新会话的技能列表可见；**实际被使用**要有该次运行的调用/读取轨迹。三者不能互相替代。Skill 本身不能代替 JUnit/pytest/Maven 等工具，也不能提供完全的组间隔离。

## 使用范例

```text
$software-testing-lab
请对当前项目的【本次实验】进行独立、真实、可复现的软件测试。
依据我提供的任务说明和原始源码，自行设计测试用例、编写自动化测试并实际执行。
不得修改生产代码，不得参考其他组测试答案。
将产物保存到本组独立目录；输出中文测试报告和命令日志。
```

## A/B/C 对比注意
- A：人工测试；B：普通 Codex；C：Codex + 本 Skill。A 组若采用 AI 提供的用例，不应标为完全独立的纯人工测试。
- B/C 使用独立工作副本、独立会话和产物目录。B 组副本及其可发现路径（包括共享父目录、用户级位置）不得包含本 Skill；在 B 组新会话核对技能列表及运行轨迹，记录“未加载”证据。仅检查副本中没有 Skill 文件不足以证明未加载。
- C 组按上文核对可发现性与实际加载证据。三组冻结相同原始程序、需求、时间预算与评价口径，记录依赖版本、人工干预和不可避免的环境差异；提示词可因 Skill 调用方式而不同。
- 盲测期间不向任一组提供其他组的用例、答案、日志或结论；完成后才汇总对比。具体口径见 `references/comparison-rubric.md`。
