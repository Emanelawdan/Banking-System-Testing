package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountMutationOriginalTest {

    @Test
    void testValidDeposit() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(true, acc.deposit(50));
        assertEquals(150, acc.getBalance(), 0.0001);
    }

    @Test
    void testValidWithdrawal() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(true, acc.withdraw(40));
        assertEquals(60, acc.getBalance(), 0.0001);
    }

    @Test
    void testZeroDeposit() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(false, acc.deposit(0));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void testNegativeDeposit() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(false, acc.deposit(-25));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void testWithdrawMoreThanBalance() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(false, acc.withdraw(150));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void testWithdrawFromSuspended() {
        Account acc = new Account("ACC-1002", 100, "Suspended");
        assertEquals(false, acc.withdraw(20));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void testDepositOnClosed() {
        Account acc = new Account("ACC-1003", 100, "Closed");
        assertEquals(false, acc.deposit(50));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void testWithdrawFromClosed() {
        Account acc = new Account("ACC-1003", 100, "Closed");
        assertEquals(false, acc.withdraw(20));
        assertEquals(100, acc.getBalance(), 0.0001);
    }

    @Test
    void testWithdrawEqualToBalance() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(true, acc.withdraw(100));
        assertEquals(0, acc.getBalance(), 0.0001);
    }

    // added to kill M7
    @Test
    void testZeroWithdrawal() {
        Account acc = new Account("ACC-1001", 100, "Verified");
        assertEquals(false, acc.withdraw(0));
        assertEquals(100, acc.getBalance(), 0.0001);
    }
}