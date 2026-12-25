package strictTdd;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CreditScoreCheckTest {

    @Test
    void shouldRejectClosedAccount() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertFalse(check.isApproved(750, 700.0, "Closed"));
    }

    @Test
    void shouldRejectSuspendedAccount() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertFalse(check.isApproved(750, 700.0, "Suspended"));
    }

    @Test
    void shouldRejectCreditScoreBelowMinimum() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertThrows(IllegalArgumentException.class,
                () -> check.isApproved(299, 700.0, "Verified"));
    }

    @Test
    void shouldRejectCreditScoreAboveMaximum() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertThrows(IllegalArgumentException.class,
                () -> check.isApproved(851, 700.0, "Verified"));
    }


    @Test
    void shouldRejectHighValueTransactionWithLowCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertFalse(check.isApproved(599, 700.0, "Verified"));
    }

    @Test
    void shouldApproveHighValueTransactionWithSufficientCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(600, 700.0, "Verified"));
    }

    @Test
    void shouldApproveLowValueTransactionWithLowCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(400, 500.0, "Verified"));
    }


}