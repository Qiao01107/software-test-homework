package com.example.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Program2Test {
    // P1: input=(3, 0, false), expected=10; see test_cases.md.
    @Test
    void P1_zeroIterations() {
        int actual = new Program2().T(3, 0, false);
        System.out.printf("P1 input=(3,0,false) expected=10 actual=%d%n", actual);
        assertEquals(10, actual, "P1");
    }

    // P2: input=(13, 2, true), expected=3; see test_cases.md.
    @Test
    void P2_breakOnFirstIteration() {
        int actual = new Program2().T(13, 2, true);
        System.out.printf("P2 input=(13,2,true) expected=3 actual=%d%n", actual);
        assertEquals(3, actual, "P2");
    }

    // P3: input=(3, 1, false), expected=20; see test_cases.md.
    @Test
    void P3_oneDoubling() {
        int actual = new Program2().T(3, 1, false);
        System.out.printf("P3 input=(3,1,false) expected=20 actual=%d%n", actual);
        assertEquals(20, actual, "P3");
    }

    // P4: input=(4, 1, false), expected=15; see test_cases.md.
    @Test
    void P4_oneAddition() {
        int actual = new Program2().T(4, 1, false);
        System.out.printf("P4 input=(4,1,false) expected=15 actual=%d%n", actual);
        assertEquals(15, actual, "P4");
    }

    // P5: input=(3, 2, false), expected=40; see test_cases.md.
    @Test
    void P5_twoDoublings() {
        int actual = new Program2().T(3, 2, false);
        System.out.printf("P5 input=(3,2,false) expected=40 actual=%d%n", actual);
        assertEquals(40, actual, "P5");
    }

    // P6: input=(4, 2, false), expected=20; see test_cases.md.
    @Test
    void P6_twoAdditions() {
        int actual = new Program2().T(4, 2, false);
        System.out.printf("P6 input=(4,2,false) expected=20 actual=%d%n", actual);
        assertEquals(20, actual, "P6");
    }
}
