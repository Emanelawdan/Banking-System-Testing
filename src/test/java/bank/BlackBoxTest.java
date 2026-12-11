package bank;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Section A: Black-box tests (EP + BVA). Based on requirements only. */
class BlackBoxTest {

    // deposit(): start balance = 100
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,     status,     amount, expected, expectedBalance
            "EP-D04,   Unverified, 50,     false,    100",
            "EP-D06,   Suspended,  50,     false,    100",
            "EP-D05,   Closed,     50,     false,    100",
            "BVA-D01,  Verified,   -1,     false,    100",     // also EP-D01
            "BVA-D02,  Verified,   0,      false,    100",     // also EP-D02
            "BVA-D03,  Verified,   0.01,   true,     100.01"   // also EP-D03
    })
    void deposit(String id, String status, double amount, boolean expected) {
        Account account = new Account(100, status);

        assertEquals(expected, account.deposit(amount));
    }

    // withdraw(): start balance = 100
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,     status,     amount, expected, expectedBalance
            "EP-W05,   Unverified, 50,     false,    100",
            "EP-W03,   Suspended,  50,     false,    100",
            "EP-W04,   Closed,     50,     false,    100",
            "BVA-W01,  Verified,   99,     true,     1",       // also EP-W01
            "BVA-W02,  Verified,   100,    true,     0",
            "BVA-W03,  Verified,   101,    false,    100",     // also EP-W02
            "BVA-W04,  Verified,   1,      true,     99",
            "BVA-W05,  Verified,   0,      false,    100",     // also EP-W06
            "BVA-W06,  Verified,   -1,     false,    100"      // also EP-W07
    })
    void withdraw(String id, String status, double amount, boolean expected) {
        Account account = new Account(100, status);

        assertEquals(expected, account.withdraw(amount));
    }

    // transfer(): sender balance = 100, receiver balance = 50
    @ParameterizedTest(name = "{0}")
    @CsvSource(nullValues = "NULL", value = {
            // id,     sender,     target,     amount, expected, senderBal, targetBal
            "EP-T02,   Verified,   NULL,       50,     false,    100,       50",
            "EP-T05,   Unverified, Verified,   50,     false,    100,       50",
            "EP-T06,   Suspended,  Verified,   50,     false,    100,       50",
            "EP-T07,   Closed,     Verified,   50,     false,    100,       50",
            "EP-T09,   Verified,   Unverified, 50,     false,    100,       50",
            "EP-T10,   Verified,   Suspended,  50,     false,    100,       50",
            "EP-T11,   Verified,   Closed,     50,     false,    100,       50",
            "BVA-T01,  Verified,   Verified,   -1,     false,    100,       50",    // also EP-T03
            "BVA-T02,  Verified,   Verified,   0,      false,    100,       50",    // also EP-T04
            "BVA-T03,  Verified,   Verified,   1,      true,     99,        51",    // also EP-T01
            "BVA-T04,  Verified,   Verified,   99,     true,     1,         149",
            "BVA-T05,  Verified,   Verified,   100,    true,     0,         150",
            "BVA-T06,  Verified,   Verified,   101,    false,    100,       50"     // also EP-T08
    })
    void transfer(String id, String senderStatus, String targetStatus, double amount, boolean expected) {
        Account sender = new Account(100, senderStatus);
        Account target = (targetStatus == null) ? null : new Account(50, targetStatus);

        assertEquals(expected, sender.transfer(target, amount));
    }
}