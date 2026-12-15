package com.example.lab3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CodexLab3Program1Test {

    // M1: input (3, 0, 5), expected 11; D1 baseline A=true, B=true.
    @Test
    void m1BothConditionsTrue() {
        assertEquals(11, new Program1().Example(3, 0, 5), "M1: (5 + 3) + 3 = 11");
    }

    // M2: input (2, 0, 5), expected 2; M1/M2 prove A independently changes D1.
    @Test
    void m2FirstConditionFalse() {
        assertEquals(2, new Program1().Example(2, 0, 5), "M2: 0 + 2 = 2");
    }

    // M3: input (3, 1, 5), expected 3; M1/M3 prove B independently changes D1.
    @Test
    void m3SecondConditionFalse() {
        assertEquals(3, new Program1().Example(3, 1, 5), "M3: 0 + 3 = 3");
    }

    // M4: input (6, 0, 5), expected 17; C=true, D=false (D is short-circuited).
    @Test
    void m4OrFirstConditionTrue() {
        assertEquals(17, new Program1().Example(6, 0, 5), "M4: (5 + 6) + 6 = 17");
    }

    // M5: input (6, 0, 6), expected 12; M4/M5 prove C independently changes D2.
    @Test
    void m5BothOrConditionsFalse() {
        assertEquals(12, new Program1().Example(6, 0, 6), "M5: (6 + 6) + 0 = 12");
    }

    // M6: input (5, 0, 6), expected 16; M5/M6 prove D independently changes D2.
    @Test
    void m6OrSecondConditionTrue() {
        assertEquals(16, new Program1().Example(5, 0, 6), "M6: (6 + 5) + 5 = 16");
    }
}
