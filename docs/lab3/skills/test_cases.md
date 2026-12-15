# 测试用例与追踪

需求基线是题目给定算法：R1=D1控制初始加法；R2=D2选择加x或y；R3=零次循环返回10；R4=flag真首轮减10并break；R5=整除时每轮倍增；R6=不整除时每轮加5。它们是算法规则编号，不是用户未提供的业务需求。

无外部夹具；每个方法创建一个被测对象；输入顺序分别为(x,y,z)/(num,k,flag)。固定期望在执行前写入测试，手算展开见 analysis.md。两个类共11个独立@Test，非参数化。

| 用例ID | 规则 | 技术 | 输入 | 期望 | 断言 | 实际/结果 | 优先级/目的 |
| --- | --- | --- | --- | --- | --- | --- | --- |
| M1 | R1/R2 | MC/DC | (3,0,6) | 12 | assertEquals(12, actual) | 12 / 通过 | 高；D1真；A/B/D基准 |
| M2 | R1 | MC/DC+边界 | (2,0,6) | 2 | assertEquals(2, actual) | 2 / 通过 | 高；A假；x=2/3边界 |
| M3 | R1 | MC/DC | (3,1,6) | 3 | assertEquals(3, actual) | 3 / 通过 | 高；B假；y=0/非0 |
| M4 | R2 | MC/DC+边界 | (6,1,6) | 1 | assertEquals(1, actual) | 1 / 通过 | 高；D假；x=z；else加非0 y |
| M5 | R2 | MC/DC+边界 | (6,1,5) | 6 | assertEquals(6, actual) | 6 / 通过 | 高；C真；z=5/6边界 |
| P1 | R3 | 基本路径+边界 | (3,0,false) | 10 | assertEquals(10, actual) | 10 / 通过 | 高；零次循环，k=0 |
| P2 | R4 | 基本路径 | (13,2,true) | 3 | assertEquals(3, actual) | 3 / 通过 | 高；k=2仍首轮break |
| P3 | R5 | 基本路径+边界 | (3,1,false) | 20 | assertEquals(20, actual) | 20 / 通过 | 高；k=1，整除分支 |
| P4 | R6 | 基本路径+边界 | (4,1,false) | 15 | assertEquals(15, actual) | 15 / 通过 | 高；k=1，非整除分支 |
| P5 | R5 | 循环补充 | (3,2,false) | 40 | assertEquals(40, actual) | 40 / 通过 | 高；两次倍增累积 |
| P6 | R6 | 循环补充 | (4,2,false) | 20 | assertEquals(20, actual) | 20 / 通过 | 高；两次加法累积 |

以上实际值来自运行 `20261215T182622+0800` 的Surefire XML中各测试的 system-out，首次运行结果相同。逐例证据：`evidence/20261215T182622+0800/TEST-com.example.lab3.Program1Test.xml` 的 `M编号_` testcase 或 Program2 对应 XML 的 `P编号_` testcase；测试方法名与源码同名。运行器默认顺序不等于用例编号顺序，测试间无依赖。
