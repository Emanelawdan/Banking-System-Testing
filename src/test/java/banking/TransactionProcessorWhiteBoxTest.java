package banking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

//class TransactionProcessor:  validateTransactionMetrics()
class TransactionProcessorWhiteBoxTest {

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            // id,      status,    amount, creditScore, expected
            "WB-P01,    Closed,    50,     700,         false",   // D1 true
            "WB-P02,    Verified,  0,      700,         false",   // D1 false D2 true
            "WB-P03,    Suspended, 150,    700,         false",   // D1 false D2 false D3 true(both conditions)
            "WB-P04,    Suspended, 50,     700,         true",    // D1 false D2 false D3 false(second condition)
            "WB-P05,    Verified,  600,    500,         false",   // D1 false D2 false D3 false(first condition) D4 true(both conditions)
            "WB-P06,    Verified,  400,    500,         true"    // D1 false D2 false D3 false(first condition) D4 false(second condition)
    })
    void validateTransactionMetrics(String id, String status, double amount,
                                    int creditScore, boolean expected) {
        assertEquals(expected,
                TransactionProcessor.validateTransactionMetrics(amount, 5000, status, creditScore));
    }
}