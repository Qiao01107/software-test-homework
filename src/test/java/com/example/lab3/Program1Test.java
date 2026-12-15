
package com.example.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class Program1Test {

    Program1 program = new Program1();


    @Test
    public void testTC1() {
        assertEquals(16, program.Example(3, 0, 10));
    }


    @Test
    public void testTC2() {
        assertEquals(2, program.Example(2, 0, 10));
    }


    @Test
    public void testTC3() {
        assertEquals(3, program.Example(3, 1, 10));
    }

    @Test
    public void testTC4() {
        assertEquals(14, program.Example(8, 0, 6));
    }

    @Test
    public void testTC5() {
        assertEquals(21, program.Example(8, 0, 5));
    }
}
