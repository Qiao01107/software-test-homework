# 实验四测试用例

预期来自题目和指导书，在执行前固定。所有用例优先级为 P1（题目必做），测试类包名均为 `study.myconnect.cn`。位置修正后的最终执行轮为 `20261215T192815+0800`，类名为 `skillslab4CalculatorTest` 和 `skillslab4StudentTest`。

| ID / 方法 | 需求 | 技术及目的 | 输入 | 原始断言或规则预期 | 实际结果 | 判定 |
| --- | --- | --- | --- | --- | --- | --- |
| C01 / testadd | C-R1：观察 Failure | 指导书指定断言 | add(3,3) | assertEquals(5, new Calculator().add(3, 3)); 预期观察 Failure | 返回6，AssertionError expected:<5> but was:<6> | Failure，符合实验观察目标 |
| C02 / testdivide | C-R2：观察 Error | 异常传播 | divide(6,0) | assertEquals(1, new Calculator().divide(6, 0)); 预期观察 Error | ArithmeticException，/ by zero，无返回值 | Error，符合实验观察目标 |
| S01 / negativeAgeThrows | S-R1 | 无效等价类，负年龄 | -1 | IllegalArgumentException，消息严格等于 age should be >=18 | 类型及消息匹配 | Passed |
| S02 / zeroAgeThrows | S-R1 | 异常边界上界 | 0 | IllegalArgumentException，消息严格等于 age should be >=18 | 类型及消息匹配 | Passed |
| S03 / ageOneCannotVote | S-R2 | 有效年龄下界 | 1 | assertFalse，正常返回 false | false，无意外异常 | Passed |
| S04 / ageSeventeenCannotVote | S-R2 | 投票边界前一点 | 17 | assertFalse，正常返回 false | false，无意外异常 | Passed |
| S05 / ageEighteenCanVote | S-R3 | 投票年龄边界 | 18 | assertTrue，正常返回 true | true，无意外异常 | Passed |
| S06 / ageSixtyFiveCanVote | S-R3 | 成年等价类代表 | 65 | assertTrue，正常返回 true | true，无意外异常 | Passed |

前置条件：JUnit 4.13.2，JUnit4Provider，独立 Maven 工程，每个测试使用新的对象。S01/S02 的异常被 ExpectedException 正确匹配后属于通过，不计入 Error。

证据：`evidence/runs/20261215T192815+0800/surefire-reports/TEST-study.myconnect.cn.skillslab4CalculatorTest.xml` 与 `TEST-study.myconnect.cn.skillslab4StudentTest.xml` 中相应 testcase 节点。通过条目表示代码中的断言/Rule 验证成功，Surefire 并不额外打印每个正常返回值。
