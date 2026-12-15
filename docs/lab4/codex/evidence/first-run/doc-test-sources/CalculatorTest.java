package study.myconnect.cn;

import com.example.lab4.Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculatorTest {
    /** 输入 (3, 3)；预期 5；目的：保留指导书断言，观察实际 6 引发的 Failure。 */
    @Test
    public void testadd() {
        assertEquals(5, new Calculator().add(3, 3));
    }

    /** 输入 (6, 0)；预期 1；目的：观察断言执行前除零引发的 Error。 */
    @Test
    public void testdivide() {
        assertEquals(1, new Calculator().divide(6, 0));
    }
}
