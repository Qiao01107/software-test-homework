
package com.example.lab1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testPositiveNumbers() {
        assertEquals(3, calculator.add(1, 2));
    }

    @Test
    void testFirstNumberZero() {
        assertEquals(0, calculator.add(0, 1));
    }

    @Test
    void testFirstNumberNegative() {
        assertEquals(0, calculator.add(-1, 2));
    }

    @Test
    void testSecondNumberZero() {
        assertEquals(0, calculator.add(2, 0));
    }

    @Test
    void testSecondNumberNegative() {
        assertEquals(0, calculator.add(2, -1));
    }
}
