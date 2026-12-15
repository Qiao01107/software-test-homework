package study.myconnect.cn;

import com.example.lab4.Student;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class StudentTest {
    @Rule
    public ExpectedException thrown = ExpectedException.none();

    /** 输入 -1；预期指定异常及完整信息；目的：验证负年龄的异常分支。 */
    @Test
    public void testNegativeAge() {
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage(equalTo("age should be >=18"));
        new Student().canVote(-1);
    }

    /** 输入 0；预期指定异常及完整信息；目的：验证非法年龄上边界。 */
    @Test
    public void testZeroAge() {
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage(equalTo("age should be >=18"));
        new Student().canVote(0);
    }

    /** 输入 1；预期 false；目的：验证合法年龄下边界。 */
    @Test
    public void testAgeOne() {
        assertFalse(new Student().canVote(1));
    }

    /** 输入 17；预期 false；目的：验证未达投票年龄的上边界。 */
    @Test
    public void testAgeSeventeen() {
        assertFalse(new Student().canVote(17));
    }

    /** 输入 18；预期 true；目的：验证达到投票年龄的下边界。 */
    @Test
    public void testAgeEighteen() {
        assertTrue(new Student().canVote(18));
    }

    /** 输入 65；预期 true；目的：验证较大年龄正常返回。 */
    @Test
    public void testAgeSixtyFive() {
        assertTrue(new Student().canVote(65));
    }
}
