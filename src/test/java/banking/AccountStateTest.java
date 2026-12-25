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
        @Test
        void Test11_InvalidTransitions() {
            Account unverified = new Account("ACC012", 1000.0, "Unverified");
            Account verified = new Account("ACC013", 1000.0, "Verified");
            Account suspended = new Account("ACC014", 1000.0, "Suspended");
            Account closed = new Account("ACC015", 1000.0, "Closed");

            unverified.updateStatus("Violation");
            assertEquals("Unverified", unverified.getStatus());
            unverified.updateStatus("Appeal");
            assertEquals("Unverified", unverified.getStatus());

            verified.updateStatus("Verify");
            assertEquals("Verified", verified.getStatus());
            verified.updateStatus("Appeal");
            assertEquals("Verified", verified.getStatus());

            suspended.updateStatus("Verify");
            assertEquals("Suspended", suspended.getStatus());
            suspended.updateStatus("Violation");
            assertEquals("Suspended", suspended.getStatus());

            closed.updateStatus("Verify");
            assertEquals("Closed", closed.getStatus());
            closed.updateStatus("Violation");
            assertEquals("Closed", closed.getStatus());
            closed.updateStatus("AdminAction");
            assertEquals("Closed", closed.getStatus());
            closed.updateStatus("Appeal");
            assertEquals("Closed", closed.getStatus());
        }

        @Test
        void Test12_VerifiedAccountTransactions() {
            Account acc = new Account("ACC016", 1000.0, "Verified");
            Account target = new Account("ACC017", 500.0, "Verified");

            assertTrue(acc.deposit(100.0));
            assertTrue(acc.withdraw(100.0));
            assertTrue(acc.transfer(target, 100.0, 1000.0));
            assertEquals(900.0, acc.getBalance());
            assertEquals(600.0, target.getBalance());
        }

        @Test
        void Test13_ClosedAccountTransactions() {
            Account acc = new Account("ACC018", 1000.0, "Closed");
            Account target = new Account("ACC019", 500.0, "Verified");

            assertFalse(acc.withdraw(100.0));
            assertFalse(acc.transfer(target, 100.0, 1000.0));
            assertEquals(1000.0, acc.getBalance());
            assertEquals(500.0, target.getBalance());
        }

        @Test
        void Test14_UnverifiedAccountTransactions() {
            Account acc = new Account("ACC020", 1000.0, "Unverified");

            assertFalse(acc.deposit(100.0));
            assertFalse(acc.withdraw(100.0));
            assertEquals(1000.0, acc.getBalance());
        }
    }

