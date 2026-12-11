
import bank.Account;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountStateCoverageTest {

    @Test
    void SC1_VerifiedState() {
        Account acc = new Account(1000, "Unverified");

        assertEquals("Unverified", acc.getStatus());

        assertTrue(acc.verify());
        assertEquals("Verified", acc.getStatus());
    }

    @Test
    void SC2_ClosedState() {
        Account acc = new Account(1000, "Unverified");

        assertEquals("Unverified", acc.getStatus());

        assertTrue(acc.violation());
        assertEquals("Suspended", acc.getStatus());

        assertTrue(acc.adminAction());
        assertEquals("Closed", acc.getStatus());
    }

        @Test
        void SC3_VerifyEvent() {
            Account acc = new Account(1000, "Unverified");

            assertEquals("Unverified", acc.getStatus());

            assertTrue(acc.verify());
            assertEquals("Verified", acc.getStatus());
        }

        @Test
        void SC4_ViolationAndAdminActionEvents() {
            Account acc = new Account(1000, "Unverified");

            assertEquals("Unverified", acc.getStatus());

            assertTrue(acc.violation());
            assertEquals("Suspended", acc.getStatus());

            assertTrue(acc.adminAction());
            assertEquals("Closed", acc.getStatus());
        }

        @Test
        void SC5_AppealEvent() {
            Account acc = new Account(1000, "Unverified");

            assertEquals("Unverified", acc.getStatus());

            assertTrue(acc.violation());
            assertEquals("Suspended", acc.getStatus());

            assertTrue(acc.appeal());
            assertEquals("Verified", acc.getStatus());
        }
    @Test
    void SC6_VerifyTransition() {
        Account acc = new Account(1000, "Unverified");

        assertEquals("Unverified", acc.getStatus());

        assertTrue(acc.verify());
        assertEquals("Verified", acc.getStatus());
    }

    @Test
    void SC7_ViolationAdminActionAndAppealTransitions() {
        Account acc = new Account(1000, "Unverified");

        assertEquals("Unverified", acc.getStatus());

        assertTrue(acc.violation());
        assertEquals("Suspended", acc.getStatus());

        assertTrue(acc.adminAction());
        assertEquals("Closed", acc.getStatus());

        assertTrue(acc.appeal());
        assertEquals("Suspended", acc.getStatus());
    }

    @Test
    void SC8_ViolationAndAppealTransitions() {
        Account acc = new Account(1000, "Unverified");

        assertEquals("Unverified", acc.getStatus());

        assertTrue(acc.violation());
        assertEquals("Suspended", acc.getStatus());

        assertTrue(acc.appeal());
        assertEquals("Verified", acc.getStatus());
    }
    @Test
    void Test9_SuspendedAccountTransactions() {
        Account acc = new Account(1000, "Suspended");
        Account target = new Account(500, "Verified");

        assertFalse(acc.withdraw(100));
        assertFalse(acc.transfer(target, 100));

        assertEquals(1000, acc.getBalance());
    }
    @Test
    void Test10_ClosedAccountDeposit() {
        Account acc = new Account(1000, "Closed");

        assertFalse(acc.deposit(100));

        assertEquals(1000, acc.getBalance());
    }
    }


