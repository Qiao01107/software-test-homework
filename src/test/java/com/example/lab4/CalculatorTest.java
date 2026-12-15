package com.example.lab4;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorTest {

    @Test
    public void testadd() {

        assertEquals(5, new Calculator().add(3, 3));

    }

    @Test
    public void testdivide() {

        assertEquals(1, new Calculator().divide(6, 0));

    }
}
