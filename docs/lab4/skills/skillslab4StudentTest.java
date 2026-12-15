package study.myconnect.cn;

import com.example.lab4.Student;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class skillslab4StudentTest {
    @Rule
    public ExpectedException thrown = ExpectedException.none();

    // S01: Negative age must throw with the exact guide message.
    @Test
    public void negativeAgeThrows() {
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage(equalTo("age should be >=18"));
        new Student().canVote(-1);
    }

    // S02: Zero is the upper boundary of invalid ages.
    @Test
    public void zeroAgeThrows() {
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage(equalTo("age should be >=18"));
        new Student().canVote(0);
    }

    // S03: First valid age is below voting age.
    @Test
    public void ageOneCannotVote() {
        assertFalse(new Student().canVote(1));
    }

    // S04: Last age below voting age.
    @Test
    public void ageSeventeenCannotVote() {
        assertFalse(new Student().canVote(17));
    }

    // S05: First voting age.
    @Test
    public void ageEighteenCanVote() {
        assertTrue(new Student().canVote(18));
    }

    // S06: Representative adult age.
    @Test
    public void ageSixtyFiveCanVote() {
        assertTrue(new Student().canVote(65));
    }
}
