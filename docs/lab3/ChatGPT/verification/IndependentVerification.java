package com.example.lab3;

/**
 * Independent functional verification harness.
 * This is NOT JUnit; it executes the same inputs and checks expected results
 * without requiring Maven or downloading JUnit artifacts.
 */
public class IndependentVerification {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String id, int expected, int actual) {
        if (expected == actual) {
            passed++;
            System.out.println("PASS " + id + " expected=" + expected + " actual=" + actual);
        } else {
            failed++;
            System.out.println("FAIL " + id + " expected=" + expected + " actual=" + actual);
        }
    }

    public static void main(String[] args) {
        Program1 p1 = new Program1();
        Program2 p2 = new Program2();

        System.out.println("=== Program1 MC/DC functional checks ===");
        check("P1-TC1", 16, p1.Example(3, 0, 10));
        check("P1-TC2", 2,  p1.Example(2, 0, 10));
        check("P1-TC3", 3,  p1.Example(3, 1, 10));
        check("P1-TC4", 14, p1.Example(8, 0, 6));
        check("P1-TC5", 21, p1.Example(8, 0, 5));

        System.out.println("=== Program2 basic-path functional checks ===");
        check("P2-TC1", 10, p2.T(5, 0, true));
        check("P2-TC2", 15, p2.T(25, 1, true));
        check("P2-TC3", 20, p2.T(6, 1, false));
        check("P2-TC4", 15, p2.T(5, 1, false));
        check("P2-TC5", 40, p2.T(6, 2, false));
        check("P2-TC6", 20, p2.T(5, 2, false));

        System.out.println("=== SUMMARY ===");
        System.out.println("TOTAL=" + (passed + failed));
        System.out.println("PASSED=" + passed);
        System.out.println("FAILED=" + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }
}
