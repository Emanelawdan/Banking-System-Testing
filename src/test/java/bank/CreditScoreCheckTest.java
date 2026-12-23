
package bank;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class CreditScoreCheckTest {

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "TDD03, 300, 700, Verified, false",
            "TDD04, 301, 700, Verified, false",
            "TDD05, 599, 700, Verified, false",
            "TDD06, 600, 700, Verified, true",
            "TDD07, 601, 700, Verified, true",
            "TDD08, 849, 700, Verified, true",
            "TDD09, 850, 700, Verified, true",
            "TDD12, 400, 200, Verified, true",
            "TDD13, 400, 700, Verified, false",
            "TDD14, 750, 700, Verified, true",
            "TDD15, 400, 499.99, Verified, true",
            "TDD16, 400, 500.00, Verified, true",
            "TDD17, 400, 500.01, Verified, false",
            "TDD18, 750, 499.99, Verified, true",
            "TDD19, 750, 500.00, Verified, true",
            "TDD20, 750, 500.01, Verified, true",
            "TDD21, 750, 200, Closed, false",
            "TDD22, 750, 700, Closed, false",
            "TDD23, 750, 200, Suspended, false",
            "TDD24, 750, 700, Suspended, false",
            "TDD25, 299, 700, Closed, false",
            "TDD26, 851, 700, Suspended, false"
    })
    void testTransactionApproval(
            String testId,
            int creditScore,
            double amount,
            String accountStatus,
            boolean expected) {

        CreditScoreCheck check = new CreditScoreCheck();

        boolean actual = check.isApproved(
                creditScore, amount, accountStatus);

        assertEquals(expected, actual, testId);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "TDD01, 200, 700, Verified",
            "TDD02, 299, 700, Verified",
            "TDD10, 851, 700, Verified",
            "TDD11, 900, 700, Verified",
            "TDD27, 299, 200, Verified",
            "TDD28, 851, 200, Verified"
    })
    void testInvalidCreditScore(
            String testId,
            int creditScore,
            double amount,
            String accountStatus) {

        CreditScoreCheck check = new CreditScoreCheck();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> check.isApproved(
                        creditScore, amount, accountStatus),
                testId
        );

        assertEquals(
                "Invalid credit score. Score must be between 300 and 850.",
                exception.getMessage(),
                testId
        );
    }
}
