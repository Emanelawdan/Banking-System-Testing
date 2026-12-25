package strictTdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

    @Test
    void shouldRejectClosedAccountBeforeValidatingCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertFalse(check.isApproved(299, 700.0, "Closed"));
    }

    @Test
    void shouldRejectSuspendedAccountBeforeValidatingCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertFalse(check.isApproved(851, 700.0, "Suspended"));
    }

    @Test
    void shouldAcceptMinimumValidCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(300, 200.0, "Verified"));
    }

    @Test
    void shouldAcceptMaximumValidCreditScore() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(850, 200.0, "Verified"));
    }

    @Test
    void shouldAcceptCreditScoreJustAboveMinimum() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(301, 200.0, "Verified"));
    }

    @Test
    void shouldAcceptCreditScoreJustBelowMaximum() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(849, 200.0, "Verified"));
    }

    @Test
    void shouldApproveCreditScoreJustAboveThreshold() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(601, 700.0, "Verified"));
    }

    @Test
    void shouldApproveAmountJustBelowHighValueLimit() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertTrue(check.isApproved(400, 499.99, "Verified"));
    }

    @Test
    void shouldRejectAmountJustAboveHighValueLimit() {
        CreditScoreCheck check = new CreditScoreCheck();

        assertFalse(check.isApproved(400, 500.01, "Verified"));
    }

    @Test
    void shouldReturnCorrectInvalidCreditScoreMessage() {
        CreditScoreCheck check = new CreditScoreCheck();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> check.isApproved(299, 700.0, "Verified")
        );

        assertEquals(
                "Invalid credit score. Score must be between 300 and 850.",
                exception.getMessage()
        );
    }
}