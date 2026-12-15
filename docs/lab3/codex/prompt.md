# 实验三任务与约束记录

用户原始任务（展开消息中的换行转义）：

> 你现在负责完成软件测试实验三，项目根目录为当前工作区 software-testing。被测程序：src/main/java/com/example/lab3/Program1.java 和 Program2.java。程序1做MC/DC覆盖测试，程序2做基本路径测试。
>
> 阶段一：阅读两个程序的完整源码和pom.xml，确认JDK、JUnit版本及Maven配置；独立分析，不参考其他测试组用例；禁止修改、重构、修复被测业务代码。
>
> 阶段二：程序1识别两个复合判定、拆分基本条件、设计满足MC/DC的测试用例并证明独立影响；程序2绘制控制流图、计算环形复杂度、找出独立路径、为每条路径设计用例，并补充循环重复执行测试。
>
> 阶段三：生成Program1Test.java和Program2Test.java，保持package com.example.lab3，使用pom.xml中配置的JUnit版本。只允许新增测试代码、测试文档和必要测试配置，不允许修改被测程序。每组用例注明输入、预期输出和覆盖目的。
>
> 阶段四：执行mvn clean test，保存完整日志，检查测试发现数量，记录通过、失败、错误和跳过。失败时保留首次失败证据并分析原因，不得擅自修改业务代码或期望值来追求全绿。
>
> 阶段五：在docs/lab3/codex/保存prompt.md、analysis.md、test_cases.md、Program1Test.java、Program2Test.java、maven-test.log、test_report.md、README.md。总结设计正确性、覆盖完整性、执行结果和人工干预情况。不得伪造测试结果、覆盖率或执行记录。

## 人工澄清

发现已有同包同名测试后，助手询问是否采用隔离测试配置；未读取现有测试内容。用户回复原文：

> 保留已有的测试，你可以CodexLab3xxx.java这样命名，去创建新的文件

据此新增 CodexLab3Program1Test.java、CodexLab3Program2Test.java；本目录按原任务名称保留相同内容的源码归档，不新增隔离 POM，不修改原 POM。

适用用户 AGENTS.md：先分析、最小改动、只改必要文件、明确验证标准；不删除文件、不改业务代码、不参考其他组用例、不修改期望值追求通过。预期值在执行前由源码手工推导。
