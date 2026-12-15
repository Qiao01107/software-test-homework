
package com.example.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Program2Test {

    Program2 program = new Program2();

    @Test
    public void testP1() {
        assertEquals(10, program.T(5, 0, true));
    }

    @Test
    public void testP2() {
        assertEquals(15, program.T(25, 1, true));
    }

    @Test
    public void testP3() {
        assertEquals(20, program.T(6, 1, false));
    }

    @Test
    public void testP4() {
        assertEquals(15, program.T(5, 1, false));
    }

    @Test
    public void testLoopTwice1() {
        assertEquals(40, program.T(6, 2, false));
    }

    @Test
    public void testLoopTwice2() {
        assertEquals(20, program.T(5, 2, false));
    }
}
