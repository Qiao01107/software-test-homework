package com.example.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * DeepSeek V4 Pro + software-testing-lab Skill 独立实验组
 * 实验二：JUnit 5 白盒测试 —— 四种覆盖标准（语句 / 判定 / 条件 / 条件-判定）
 *
 * 被测方法：com.example.lab2.Calculator#Example(int x, int y, int z)
 *
 * 控制流与覆盖要素：
 *   S1: int result = 0;                         （可执行语句）
 *   D1: if (x >= 3 && y == 0)                   （复合判定，短路 &&）
 *       C1: x >= 3    C2: y == 0
 *     - true  分支:  S2: result = z + x;
 *     - false 分支:  落入下一条 if（无 else，隐式空分支）
 *   D2: if (z <= 5 || x < z)                    （复合判定，短路 ||）
 *       C3: z <= 5    C4: x < z
 *     - true  分支:  S3: result = result + x;
 *     - false 分支:  S4: result = result + y;   （else）
 *   S5: return result;
 *
 * 基本条件: C1(x>=3), C2(y==0), C3(z<=5), C4(x<z)
 * 复合判定: D1 = C1 && C2,  D2 = C3 || C4
 * 短路约定: T=真, F=假, NE=未求值(Not Evaluated)
 */
public class DeepSeekSkillLab2CoverageTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("TC01 x=3,y=0,z=5: C1=T,C2=T,D1=T,C3=T,C4=NE,D2=T -> 11")
    void tc01_decision1True_orShortCircuit_returns11() {
        assertEquals(11, calculator.Example(3, 0, 5));
    }

    @Test
    @DisplayName("TC02 x=2,y=1,z=7: C1=F,C2=NE,D1=F,C3=F,C4=T,D2=T -> 2")
    void tc02_condition1False_andShortCircuit_condition4True_returns2() {
        assertEquals(2, calculator.Example(2, 1, 7));
    }

    @Test
    @DisplayName("TC03 x=5,y=1,z=3: C1=T,C2=F,D1=F,C3=T,C4=NE,D2=T -> 5")
    void tc03_condition2False_decision1False_orShortCircuit_returns5() {
        assertEquals(5, calculator.Example(5, 1, 3));
    }

    @Test
    @DisplayName("TC04 x=8,y=2,z=6: C1=T,C2=F,D1=F,C3=F,C4=F,D2=F -> 2")
    void tc04_condition4False_decision2False_elseBranch_returns2() {
        assertEquals(2, calculator.Example(8, 2, 6));
    }
}
