package bank;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WhiteBoxTest {

    // deposit(): D1 = Unverified || Suspended || Closed || amount <= 0
    // Paths: P1 = D1 true (reject), P2 = D1 false (success)
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,     status,     amount, expected, expectedBalance
            "WB-D01,   Unverified, 50,     false,    100",    // P1: Unverified true
            "WB-D02,   Suspended,  50,     false,    100",    // P1: Suspended true
            "WB-D03,   Closed,     50,     false,    100",    // P1: Closed true
            "WB-D04,   Verified,   0,      false,    100",    // P1: amount <= 0 true
            "WB-D05,   Verified,   50,     true,     150"     // P2: all conditions false
    })
    void deposit(String id, String status, double amount,
                 boolean expected, double expectedBalance) {
        Account account = new Account(100, status);

        assertEquals(expected, account.deposit(amount));
        assertEquals(expectedBalance, account.getBalance());
    }

    // withdraw(): D1 = Unverified || Closed || Suspended
    //             D2 = amount > balance || amount <= 0
    // Paths: P1 = D1 true, P2 = D1 false + D2 true, P3 = success
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,     status,     amount, expected, expectedBalance
            "WB-W01,   Unverified, 50,     false,    100",    // P1: Unverified true
            "WB-W02,   Closed,     50,     false,    100",    // P1: Closed true
            "WB-W03,   Suspended,  50,     false,    100",    // P1: Suspended true
            "WB-W04,   Verified,   150,    false,    100",    // P2: amount > balance true
            "WB-W05,   Verified,   0,      false,    100",    // P2: amount <= 0 true
            "WB-W06,   Verified,   50,     true,     50"      // P3: D1 false, D2 false
    })
    void withdraw(String id, String status, double amount,
                  boolean expected, double expectedBalance) {
        Account account = new Account(100, status);

        assertEquals(expected, account.withdraw(amount));
        assertEquals(expectedBalance, account.getBalance());
    }

    // transfer(): D1 = target == null || amount <= 0
    //             D2 = !"Verified".equals(status)
    //             D3 = amount > balance
    //             D4 = !target.deposit(amount)
    // Paths: P1 = D1 true, P2 = D2 true, P3 = D3 true, P4 = D4 true, P5 = success
    @ParameterizedTest(name = "{0}")
    @CsvSource(nullValues = "NULL", value = {
            // id,     sender,     target,     amount, expected, senderBal, targetBal
            "WB-T01,   Verified,   NULL,       50,     false,    100,       50",    // P1: target == null true
            "WB-T02,   Verified,   Verified,   0,      false,    100,       50",    // P1: amount <= 0 true
            "WB-T03,   Unverified, Verified,   50,     false,    100,       50",    // P2: sender not Verified
            "WB-T04,   Verified,   Verified,   150,    false,    100,       50",    // P3: amount > balance
            "WB-T05,   Verified,   Closed,     50,     false,    100,       50",    // P4: target.deposit() fails
            "WB-T06,   Verified,   Verified,   50,     true,     50,        100"    // P5: all decisions false
    })
    void transfer(String id, String senderStatus, String targetStatus, double amount,
                  boolean expected, double expectedSenderBalance, double expectedTargetBalance) {
        Account sender = new Account(100, senderStatus);
        Account target = (targetStatus == null) ? null : new Account(50, targetStatus);

        assertEquals(expected, sender.transfer(target, amount));
        assertEquals(expectedSenderBalance, sender.getBalance());
        if (target != null) {
            assertEquals(expectedTargetBalance, target.getBalance());
        }
    }
}
