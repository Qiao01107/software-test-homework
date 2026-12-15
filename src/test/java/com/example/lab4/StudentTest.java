package com.example.lab4;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class StudentTest {

    @Rule
    public ExpectedException expectedException =
            ExpectedException.none();

    @Test
    public void testNegativeAge() {

        expectedException.expect(IllegalArgumentException.class);
        expectedException.expectMessage("age should be >=18");

        new Student().canVote(-1);
    }

    @Test
    public void testZeroAge() {

        expectedException.expect(IllegalArgumentException.class);
        expectedException.expectMessage("age should be >=18");

        new Student().canVote(0);
    }

    @Test
    public void testAgeOne() {

        assertFalse(new Student().canVote(1));
    }

    @Test
    public void testAgeSeventeen() {

        assertFalse(new Student().canVote(17));
    }

    @Test
    public void testAgeEighteen() {

        assertTrue(new Student().canVote(18));
    }

    @Test
    public void testAgeSixtyFive() {

        assertTrue(new Student().canVote(65));
    }
}