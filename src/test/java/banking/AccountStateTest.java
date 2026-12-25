package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    class AccountStateCoverageTest {

        @Test
        void SC1_AllStatesCoverage() {
            Account acc = new Account("ACC001", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("Verify");
            assertEquals("Verified", acc.getStatus());

            acc.updateStatus("Violation");
            assertEquals("Suspended", acc.getStatus());

            acc.updateStatus("AdminAction");
            assertEquals("Closed", acc.getStatus());
        }
        @Test
        void SC2_VerifyViolationAndAppealEvents() {
            Account acc = new Account("ACC002", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("Verify");
            assertEquals("Verified", acc.getStatus());

            acc.updateStatus("Violation");
            assertEquals("Suspended", acc.getStatus());

            acc.updateStatus("Appeal");
            assertEquals("Verified", acc.getStatus());
        }

        @Test
        void SC3_VerifyViolationAndAdminActionEvents() {
            Account acc = new Account("ACC003", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("Verify");
            assertEquals("Verified", acc.getStatus());

            acc.updateStatus("Violation");
            assertEquals("Suspended", acc.getStatus());

            acc.updateStatus("AdminAction");
            assertEquals("Closed", acc.getStatus());
        }
        @Test
        void SC4_VerifyViolationAndAppeal() {
            Account acc = new Account("ACC004", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("Verify");
            assertEquals("Verified", acc.getStatus());

            acc.updateStatus("Violation");
            assertEquals("Suspended", acc.getStatus());

            acc.updateStatus("Appeal");
            assertEquals("Verified", acc.getStatus());
        }

        @Test
        void SC5_VerifyViolationAndAdminAction() {
            Account acc = new Account("ACC005", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("Verify");
            assertEquals("Verified", acc.getStatus());

            acc.updateStatus("Violation");
            assertEquals("Suspended", acc.getStatus());

            acc.updateStatus("AdminAction");
            assertEquals("Closed", acc.getStatus());
        }

        @Test
        void SC6_AdminRejectFromUnverified() {
            Account acc = new Account("ACC006", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("AdminAction");
            assertEquals("Closed", acc.getStatus());
        }

        @Test
        void SC7_AdminCloseFromVerified() {
            Account acc = new Account("ACC007", 1000.0, "Unverified");
            assertEquals("Unverified", acc.getStatus());

            acc.updateStatus("Verify");
            assertEquals("Verified", acc.getStatus());

            acc.updateStatus("AdminAction");
            assertEquals("Closed", acc.getStatus());
        }
        @Test
        void Test8_ClosedAccountDeposit() {
            Account acc = new Account("ACC08", 1000.0, "Closed");

            assertFalse(acc.deposit(100.0));
            assertEquals(1000.0, acc.getBalance());
        }

        @Test
        void Test9_SuspendedAccountTransactions() {
            Account acc = new Account("ACC009", 1000.0, "Suspended");
            Account target = new Account("ACC010", 500.0, "Verified");

            assertFalse(acc.withdraw(100.0));
            assertFalse(acc.transfer(target, 100.0, 1000.0));
            assertEquals(1000.0, acc.getBalance());
            assertEquals(500.0, target.getBalance());
        }
        @Test
        void Test10_AppealFromSuspended() {
            Account acc = new Account("ACC011", 1000.0, "Suspended");

            acc.updateStatus("Appeal");

            assertEquals("Verified", acc.getStatus());
        }
    }

