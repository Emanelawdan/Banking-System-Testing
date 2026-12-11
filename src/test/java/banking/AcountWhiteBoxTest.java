
package banking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Assumptions: sender/account balance = 5000,
// target balance = 0, transfer limit = 1000

class AccountWhiteBoxTest {

    private static final double START_BALANCE = 100;

    // ---------------- deposit() ----------------

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,   status,   amount, expected, expectedBalance
            "WB-D01, Verified,   -50,    false,    100",
            "WB-D02, Verified,  50,    true,     150",
            "WB-D03, Closed, 50, false, 100"
    })
    void deposit(String id, String status, double amount,
                 boolean expected, double expectedBalance) {

        Account account = new Account("ACC-1001", START_BALANCE, status);

        assertEquals(expected, account.deposit(amount));
        assertEquals(expectedBalance, account.getBalance());
    }


    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,   status,   amount, expected, expectedBalance
            "WB-W01, Verified,   -50,    false,    100",
            "WB-W02, Verified, 6000,   false,    100",
            "WB-W03, Verified, 50,    true,     50",
            "WB-W04, Closed, 50, false, 100",
            "WB-W05, Suspended, 50, false, 100"

    })
    void withdraw(String id, String status, double amount,
                  boolean expected, double expectedBalance) {

        Account account = new Account("ACC-1001", START_BALANCE, status);

        assertEquals(expected, account.withdraw(amount));
        assertEquals(expectedBalance, account.getBalance());
    }



    @ParameterizedTest(name = "{0}")
    @CsvSource(nullValues = "NULL", value = {
            // id,   sender,   target,   amount, limit, expected, senderAfter, targetAfter
            "WB-T01, Suspended,Verified, 50,    1000,  false,    100,        0",
            "WB-T02, Verified, Verified, 150,   1000,  false,    100,        0",
            "WB-T03, Verified, Closed,   50,    1000,  false,    100,        0",
            "WB-T04, Verified, Verified, 50,    1000,  true,     50,        50",
            "WB-T05, Closed,   Verified, 50,  1000, false, 100, 0",
            "WB-T06, Verified, Verified, 0,   1000, false, 100, 0",
            "WB-T07, Verified, Verified, 50,  40,   false, 100, 0",
            "WB-T08, Verified, NULL,     50,  1000, false, 100, 0"

    })
    void transfer(String id, String senderStatus, String targetStatus,
                  double amount, double limit,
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
