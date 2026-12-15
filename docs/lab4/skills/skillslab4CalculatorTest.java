package study.myconnect.cn;

import com.example.lab4.Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class skillslab4CalculatorTest {
    // C01: Preserve the guide's expected value to observe a Failure.
    @Test
    public void testadd() {
        assertEquals(5, new Calculator().add(3, 3));
    }

    // C02: Preserve division by zero to observe an Error.
    @Test
    public void testdivide() {
        assertEquals(1, new Calculator().divide(6, 0));
    }
}
