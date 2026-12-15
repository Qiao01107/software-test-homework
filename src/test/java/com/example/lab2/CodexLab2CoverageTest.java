package com.example.lab2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CodexLab2CoverageTest {

    private final Calculator calculator = new Calculator();

    @Test
    void bothDecisionsTrueWithAndRightConditionEvaluatedAndOrShortCircuited() {
        int actual = calculator.Example(3, 0, 5);
        System.out.printf("TC01 input=(3,0,5) expected=11 actual=%d%n", actual);
        assertEquals(11, actual, "TC01 input=(3,0,5)");
    }

    @Test
    void firstDecisionFalseByLeftConditionAndSecondDecisionTrueByRightCondition() {
        int actual = calculator.Example(2, 1, 6);
        System.out.printf("TC02 input=(2,1,6) expected=2 actual=%d%n", actual);
        assertEquals(2, actual, "TC02 input=(2,1,6)");
    }

    @Test
    void bothDecisionsFalseAndElseBranchExecuted() {
        int actual = calculator.Example(6, 1, 6);
        System.out.printf("TC03 input=(6,1,6) expected=1 actual=%d%n", actual);
        assertEquals(1, actual, "TC03 input=(6,1,6)");
    }
}
