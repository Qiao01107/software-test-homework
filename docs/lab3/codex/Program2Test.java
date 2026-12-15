package com.example.lab3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CodexLab3Program2Test {

    // P1: input (6, 0, false), expected 10; while is false, zero iterations.
    @Test
    void p1ZeroIterations() {
        assertEquals(10, new Program2().T(6, 0, false), "P1: p remains 10");
    }

    // P2: input (7, 3, true), expected -3; enter while and break immediately.
    @Test
    void p2BreakExitsLoop() {
        assertEquals(-3, new Program2().T(7, 3, true), "P2: 7 - 10 = -3");
    }

    // P3: input (6, 1, false), expected 20; divisible branch, decrement, exit.
    @Test
    void p3MultiplyOnce() {
        assertEquals(20, new Program2().T(6, 1, false), "P3: 10 * 2 = 20");
    }

    // P4: input (7, 1, false), expected 15; nondivisible branch, decrement, exit.
    @Test
    void p4AddOnce() {
        assertEquals(15, new Program2().T(7, 1, false), "P4: 10 + 5 = 15");
    }

    // L1: input (6, 3, false), expected 80; multiply branch executes three times.
    @Test
    void l1MultiplyRepeatedly() {
        assertEquals(80, new Program2().T(6, 3, false), "L1: 10 * 2 * 2 * 2 = 80");
    }

    // L2: input (7, 3, false), expected 25; add branch executes three times.
    @Test
    void l2AddRepeatedly() {
        assertEquals(25, new Program2().T(7, 3, false), "L2: 10 + 5 + 5 + 5 = 25");
    }
}
