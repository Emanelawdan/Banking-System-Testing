
package bank;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CreditScoreCheckTest {

    @Test
    void testNegativeScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertThrows(IllegalArgumentException.class,
                () -> check.isApproved(-50));
    }



    @Test
    void testNegativeBoundaryScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertThrows(IllegalArgumentException.class,
                () -> check.isApproved(-1));
    }




    @Test
    void testMinimumValidScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(0);

        assertFalse(result);
    }




    @Test
    void testAboveMinimumValidScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(1);

        assertFalse(result);
    }




    @Test
    void testRejectedScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(300);

        assertFalse(result);
    }




    @Test
    void testBelowApprovalThreshold() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(599);

        assertFalse(result);
    }




    @Test
    void testMinimumApprovedScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(600);

        assertTrue(result);
    }




    @Test
    void testAboveApprovalThreshold() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(601);

        assertTrue(result);
    }




    @Test
    void testApprovedScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(700);

        assertTrue(result);
    }




    @Test
    void testBelowMaximumScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(849);

        assertTrue(result);
    }




    @Test
    void testMaximumValidScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        boolean result = check.isApproved(850);

        assertTrue(result);
    }




    @Test
    void testAboveMaximumBoundary() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertThrows(IllegalArgumentException.class,
                () -> check.isApproved(851));
    }




    @Test
    void testInvalidHighScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertThrows(IllegalArgumentException.class,
                () -> check.isApproved(900));
    }
}
