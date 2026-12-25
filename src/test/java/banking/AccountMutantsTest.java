package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountMutantsTest {

    @Test
    void testM1KilledByZeroDeposit() {
        Account orig = new Account("ACC-1001", 100, "Verified");
        AccountM1 m1 = new AccountM1("ACC-1001", 100, "Verified");

        assertEquals(false, orig.deposit(0));
        assertEquals(true, m1.deposit(0));
    }

    @Test
    void testM2KilledByClosedDeposit() {
        Account orig = new Account("ACC-1003", 100, "Closed");
        AccountM2 m2 = new AccountM2("ACC-1003", 100, "Closed");

        assertEquals(false, orig.deposit(50));
        assertEquals(true, m2.deposit(50));
    }

    @Test
    void testM3KilledByDepositBalanceCheck() {
        Account orig = new Account("ACC-1001", 100, "Verified");
        AccountM3 m3 = new AccountM3("ACC-1001", 100, "Verified");

        orig.deposit(50);
        m3.deposit(50);

        assertEquals(150, orig.getBalance(), 0.0001);
        assertEquals(50, m3.getBalance(), 0.0001);
    }

    @Test
    void testM4KilledByWithdrawFullBalance() {
        Account orig = new Account("ACC-1001", 100, "Verified");
        AccountM4 m4 = new AccountM4("ACC-1001", 100, "Verified");

        assertEquals(true, orig.withdraw(100));
        assertEquals(false, m4.withdraw(100));
    }

    @Test
    void testM5KilledBySuspendedWithdraw() {
        Account orig = new Account("ACC-1002", 100, "Suspended");
        AccountM5 m5 = new AccountM5("ACC-1002", 100, "Suspended");

        assertEquals(false, orig.withdraw(20));
        assertEquals(true, m5.withdraw(20));
    }

    @Test
    void testM6KilledByWithdrawBalanceCheck() {
        Account orig = new Account("ACC-1001", 100, "Verified");
        AccountM6 m6 = new AccountM6("ACC-1001", 100, "Verified");

        orig.withdraw(40);
        m6.withdraw(40);

        assertEquals(60, orig.getBalance(), 0.0001);
        assertEquals(140, m6.getBalance(), 0.0001);
    }

    @Test
    void testM7SurvivesValidWithdrawThenKilledByZeroWithdraw() {
        Account orig = new Account("ACC-1001", 100, "Verified");
        AccountM7 m7 = new AccountM7("ACC-1001", 100, "Verified");

        // on normal withdraw, M7 gives the same result (survives)
        assertEquals(true, orig.withdraw(40));
        assertEquals(true, m7.withdraw(40));

        // on zero withdraw, M7 gives a different result (killed)
        assertEquals(false, orig.withdraw(0));
        assertEquals(true, m7.withdraw(0));
    }

    @Test
    void testM8KilledByClosedDeposit() {
        Account orig = new Account("ACC-1003", 100, "Closed");
        AccountM8 m8 = new AccountM8("ACC-1003", 100, "Closed");

        assertEquals(false, orig.deposit(50));
        assertEquals(true, m8.deposit(50));
    }
}