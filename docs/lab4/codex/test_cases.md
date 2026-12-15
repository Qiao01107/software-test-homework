# 测试用例

以下为指导书及用户补齐源码的设计预期，首次及迁移后实际执行结果均已逐例核对，全部符合表中预期测试分类。原始证据见 evidence/first-run/surefire-reports/ 和 evidence/relocated-run/surefire-reports/。

| 类 / 测试方法 | 输入 | 预期断言或异常 | 预期测试分类 | 测试目的 |
| --- | --- | --- | --- | --- |
| CodexLab4CalculatorTest.testadd | (3,3) | assertEquals(5, add(3,3))，实际计算为 6 | Failure | 保留原始预期，观察断言失败 |
| CodexLab4CalculatorTest.testdivide | (6,0) | assertEquals(1, divide(6,0))，计算抛 ArithmeticException | Error | 保留原始除零，观察未预期异常 |
| CodexLab4StudentTest.testNegativeAge | -1 | IllegalArgumentException；完整消息 age should be >=18 | 通过 | 非法负值分支 |
| CodexLab4StudentTest.testZeroAge | 0 | IllegalArgumentException；完整消息 age should be >=18 | 通过 | 非法年龄上边界 |
| CodexLab4StudentTest.testAgeOne | 1 | false | 通过 | 合法正年龄下边界 |
| CodexLab4StudentTest.testAgeSeventeen | 17 | false | 通过 | 未达投票年龄上边界 |
| CodexLab4StudentTest.testAgeEighteen | 18 | true | 通过 | 达到投票年龄下边界 |
| CodexLab4StudentTest.testAgeSixtyFive | 65 | true | 通过 | 较大合法年龄 |

共 8 个独立 @Test 方法；实际为 6 通过、1 Failure、1 Error、0 跳过。已与 Maven 汇总、Surefire 文本与 XML 交叉核对。
