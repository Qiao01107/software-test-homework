package com.example.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 程序1：MC/DC测试。
 *
 * A: x >= 3
 * B: y == 0
 * C: z <= 5
 * D: x < z
 *
 * 配对关系：
 * A：TC1 / TC2
 * B：TC1 / TC3
 * C：TC4 / TC5
 * D：TC1 / TC4
 */
class Program1Test {

    private final Program1 program = new Program1();

    @Test
    void testTC1_Atrue_Btrue_Cfalse_Dtrue() {
        assertEquals(16, program.Example(3, 0, 10));
    }

    @Test
    void testTC2_Afalse_Btrue() {
        assertEquals(2, program.Example(2, 0, 10));
    }

    @Test
    void testTC3_Atrue_Bfalse() {
        assertEquals(3, program.Example(3, 1, 10));
    }

    @Test
    void testTC4_Cfalse_Dfalse() {
        assertEquals(14, program.Example(8, 0, 6));
    }

    @Test
    void testTC5_Ctrue_Dfalse() {
        assertEquals(21, program.Example(8, 0, 5));
    }
}
