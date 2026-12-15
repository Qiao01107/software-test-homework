package com.example.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 程序2：基本路径测试。
 *
 * P1：while条件为假，不进入循环。
 * P2：进入while，flag=true，执行break。
 * P3：进入while，flag=false，num%3==0。
 * P4：进入while，flag=false，num%3!=0。
 *
 * TC5、TC6补充验证循环执行两次。
 */
class Program2Test {

    private final Program2 program = new Program2();

    @Test
    void testP1_skipWhile() {
        assertEquals(10, program.T(5, 0, true));
    }

    @Test
    void testP2_flagTrueBreak() {
        assertEquals(15, program.T(25, 1, true));
    }

    @Test
    void testP3_numDivisibleBy3() {
        assertEquals(20, program.T(6, 1, false));
    }

    @Test
    void testP4_numNotDivisibleBy3() {
        assertEquals(15, program.T(5, 1, false));
    }

    @Test
    void testLoopTwice_divisibleBy3() {
        assertEquals(40, program.T(6, 2, false));
    }

    @Test
    void testLoopTwice_notDivisibleBy3() {
        assertEquals(20, program.T(5, 2, false));
    }
}
