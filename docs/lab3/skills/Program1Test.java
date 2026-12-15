package com.example.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Program1Test {
    // M1: input=(3, 0, 6), expected=12; see test_cases.md.
    @Test
    void M1_aTrue_bTrue_dTrue() {
        int actual = new Program1().Example(3, 0, 6);
        System.out.printf("M1 input=(3,0,6) expected=12 actual=%d%n", actual);
        assertEquals(12, actual, "M1");
    }

    // M2: input=(2, 0, 6), expected=2; see test_cases.md.
    @Test
    void M2_aFalse_bTrue() {
        int actual = new Program1().Example(2, 0, 6);
        System.out.printf("M2 input=(2,0,6) expected=2 actual=%d%n", actual);
        assertEquals(2, actual, "M2");
    }

    // M3: input=(3, 1, 6), expected=3; see test_cases.md.
    @Test
    void M3_aTrue_bFalse() {
        int actual = new Program1().Example(3, 1, 6);
        System.out.printf("M3 input=(3,1,6) expected=3 actual=%d%n", actual);
        assertEquals(3, actual, "M3");
    }

    // M4: input=(6, 1, 6), expected=1; see test_cases.md.
    @Test
    void M4_cFalse_dFalse() {
        int actual = new Program1().Example(6, 1, 6);
        System.out.printf("M4 input=(6,1,6) expected=1 actual=%d%n", actual);
        assertEquals(1, actual, "M4");
    }

    // M5: input=(6, 1, 5), expected=6; see test_cases.md.
    @Test
    void M5_cTrue_dFalse() {
        int actual = new Program1().Example(6, 1, 5);
        System.out.printf("M5 input=(6,1,5) expected=6 actual=%d%n", actual);
        assertEquals(6, actual, "M5");
    }
}
