package com.example.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * DeepSeek V4 Pro + Skills 组 —— 实验一独立 JUnit 5 单元测试。
 *
 * 被测类：com.example.lab1.Calculator#add(int num1, int num2)
 *
 * 功能需求（由需求文档推导，非程序实现结果）：
 *   1) 两个整数都大于 0 时，返回两者之和；
 *   2) 只要任意一个整数小于或等于 0，就返回 0。
 *
 * 测试方法：黑盒等价类划分 + 边界值分析。
 * 独立性说明：本类为独立新增，不参考、不覆盖任何已有测试文件，
 *            期望值一律由上述需求推导，不采用程序当前输出作为正确结果。
 */
class DeepSeekSkillCalculatorTest {

    private final Calculator calculator = new Calculator();

    // ============ 有效等价类：两个参数都 > 0，返回两者之和 ============

    @Test
    @DisplayName("TC01 两个最小正整数 1+1 -> 2")
    void twoMinimalPositiveReturnsSum() {
        assertEquals(2, calculator.add(1, 1));
    }

    @Test
    @DisplayName("TC02 两个一般正整数 3+5 -> 8")
    void twoPositiveReturnsSum() {
        assertEquals(8, calculator.add(3, 5));
    }

    @Test
    @DisplayName("TC03 两个较大正整数 1234+5678 -> 6912")
    void twoLargePositiveReturnsSum() {
        assertEquals(6912, calculator.add(1234, 5678));
    }

    // ============ 边界值：参数恰好为 0（“<=0” 的上边界） ============

    @Test
    @DisplayName("TC04 第一个参数为 0、第二个为正 (0,5) -> 0")
    void firstZeroSecondPositiveReturnsZero() {
        assertEquals(0, calculator.add(0, 5));
    }

    @Test
    @DisplayName("TC05 第一个参数为正、第二个为 0 (5,0) -> 0")
    void firstPositiveSecondZeroReturnsZero() {
        assertEquals(0, calculator.add(5, 0));
    }

    @Test
    @DisplayName("TC06 两个参数都为 0 (0,0) -> 0")
    void bothZeroReturnsZero() {
        assertEquals(0, calculator.add(0, 0));
    }

    // ============ 无效等价类：任意参数 < 0，返回 0 ============

    @Test
    @DisplayName("TC07 第一个参数为负 (-1,5) -> 0")
    void firstNegativeSecondPositiveReturnsZero() {
        assertEquals(0, calculator.add(-1, 5));
    }

    @Test
    @DisplayName("TC08 第二个参数为负 (5,-1) -> 0")
    void firstPositiveSecondNegativeReturnsZero() {
        assertEquals(0, calculator.add(5, -1));
    }

    @Test
    @DisplayName("TC09 两个参数都为负 (-1,-2) -> 0")
    void bothNegativeReturnsZero() {
        assertEquals(0, calculator.add(-1, -2));
    }
}
