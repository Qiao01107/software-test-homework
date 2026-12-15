package com.example.lab2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private final Calculator target = new Calculator();

    @Test
    void testTC01() {
        assertEquals(10, target.Example(3, 0, 4));
    }

    @Test
    void testTC02() {
        assertEquals(1, target.Example(6, 1, 6));
    }

    @Test
    void testTC03() {
        assertEquals(2, target.Example(2, 0, 6));
    }
}