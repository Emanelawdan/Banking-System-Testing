package strictTdd;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
}