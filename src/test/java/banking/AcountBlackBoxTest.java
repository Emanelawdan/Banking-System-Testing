package banking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assumptions: sender/account balance = 5000, target balance = 0, transfer limit = 1000
class AccountBlackBoxTest {

    private static final double START_BALANCE = 5000;

    // ---------------- deposit() ----------------
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,   status,     amount, expected, expectedBalance
            "BB01,   Verified,   -100,   false,    5000",   // EP-D01 negative amount
            "BB02,   Verified,   0,      false,    5000",   // EP-D02 + BVA-D02 zero amount
            "BB03,   Verified,   50,     true,     5050",   // EP-D03 valid amount
            "BB04,   Unverified, 50,     true,    5050",   // EP unverified account WILL FAIL If EXPECTED = FALSE BECAUSE deposit ALLOW SENDER TO BE UNVERFIED
            "BB05,   Closed,     50,     false,    5000",   // EP closed account
            "BB06,   Suspended,  50,     true,    5050",   // EP suspended account WILL FAIL If EXPECTED = FALSE BECAUSE deposit ALLOW SENDER TO BE suspended
            "BB07,   Verified,   -1,     false,    5000",   // BVA-D01 just below zero
            "BB08,   Verified,   1,      true,     5001"    // BVA-D03 just above zero
    })
    void deposit(String id, String status, double amount,
                 boolean expected, double expectedBalance) {
        Account account = new Account("ACC-1001", START_BALANCE, status);

        assertEquals(expected, account.deposit(amount));
        assertEquals(expectedBalance, account.getBalance());
    }

    // ---------------- withdraw() ----------------
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,   status,     amount, expected, expectedBalance
            "BB09,   Verified,   50,     true,     4950",   // EP-W01 valid withdrawal
            "BB10,   Verified,   6000,   false,    5000",   // EP-W02 amount greater than balance
            "BB11,   Suspended,  50,     false,    5000",   // EP-W03 suspended account
            "BB12,   Closed,     50,     false,    5000",   // EP-W04 closed account
            "BB13,   Verified,   0,      false,    5000",   // EP-W05 + BVA-W05 zero amount
            "BB14,   Verified,   -50,    false,    5000",   // EP-W06 negative amount
            "BB15,   Verified,   4999,   true,     1",      // BVA-W01 just below balance
            "BB16,   Verified,   5000,   true,     0",      // BVA-W02 exactly the balance
            "BB17,   Verified,   5001,   false,    5000",   // BVA-W03 just above balance
            "BB18,   Verified,   1,      true,     4999",   // BVA-W04 just above zero
            "BB19,   Verified,   -1,     false,    5000"    // BVA-W06 just below zero
    })
    void withdraw(String id, String status, double amount,
                  boolean expected, double expectedBalance) {
        Account account = new Account("ACC-1001", START_BALANCE, status);

        assertEquals(expected, account.withdraw(amount));
        assertEquals(expectedBalance, account.getBalance());
    }

    // ---------------- transfer() ----------------
    @ParameterizedTest(name = "{0}")
    @CsvSource(nullValues = "NULL", value = {
            // id,   sender,     target,   amount, limit, expected, senderAfter, targetAfter
            "BB20,   Verified,   Verified, 1000,   1000,  true,     4000,        1000",   // EP-T01 valid transfer
            "BB21,   Verified,   NULL,     50,     1000,  false,    5000,        0",      // EP-T02 null target
            "BB22,   Verified,   Verified, -50,    1000,  false,    5000,        0",      // EP-T03 negative amount
            "BB23,   Verified,   Verified, 0,      1000,  false,    5000,        0",      // EP-T04 + BVA-T02 zero amount
            "BB24,   Unverified, Verified, 50,     1000,  true,    4950,        50",      // EP-T05 unverified sender  WILL FAIL If EXPECTED = FALSE BECAUSE TRANSFER ALLOW SENDER TO BE UNVERFIED
            "BB25,   Suspended,  Verified, 50,     1000,  false,    5000,        0",      // EP-T06 suspended sender
            "BB26,   Verified,   Verified, 6150,   10000,  false,    5000,        0",      // EP-T07 amount greater than balance
            "BB27,   Verified,   Verified, 2000,   1000,  false,    5000,        0",      // EP-T08 amount greater than limit
            "BB28,   Verified,   Closed,   50,     1000,  false,    5000,        0",      // EP-T09 closed target
            "BB29,   Verified,   Verified, -1,     1000,  false,    5000,        0",      // BVA-T01 just below zero
            "BB30,   Verified,   Verified, 1,      1000,  true,     4999,        1",      // BVA-T03 just above zero
            "BB31,   Verified,   Verified, 4999,   10000, true,        1,        4999",      // BVA-T04 just below balance
            "BB32,   Verified,   Verified, 5000,   10000, true,    0,        5000",      // BVA-T05 exactly the balance
            "BB33,   Verified,   Verified, 5001,   10000, false,    5000,        0",      // BVA-T06 above balance
            "BB34,   Verified,   Verified, 999,    1000,  true,     4001,        999",    // BVA-T07 just below limit
            "BB35,   Verified,   Verified, 1000,   1000,  true,     4000,        1000",   // BVA-T08 exactly the limit
            "BB36,   Verified,   Verified, 1001,   1000,  false,    5000,        0"       // BVA-T09 just above limit
    })
    void transfer(String id, String senderStatus, String targetStatus, double amount, double limit,
                  boolean expected, double senderAfter, double targetAfter) {
        Account sender = new Account("ACC-1001", START_BALANCE, senderStatus);
        Account target = (targetStatus == null) ? null : new Account("ACC-2002", 0, targetStatus);

        assertEquals(expected, sender.transfer(target, amount, limit));
        assertEquals(senderAfter, sender.getBalance());
        if (target != null) {
            assertEquals(targetAfter, target.getBalance());
        }
    }
}