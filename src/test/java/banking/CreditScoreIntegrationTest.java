
package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CreditScoreIntegrationTest {

    private Account source;
    private Account target;
    private CreditCheckedTransferService service;

    @BeforeEach
    void setUp() {
        AccountService accounts = new AccountService();

        source = new Account("ACC-1001", 2000, "Verified");
        target = new Account("ACC-1002", 100, "Verified");

        accounts.addAccount(source);
        accounts.addAccount(target);

        service = new CreditCheckedTransferService(accounts);
    }

    @Test
    void testLowValueTransferWithLowCreditScore() {

        String result = service.transfer(
                "ACC-1001", "ACC-1002", 500, 400);

        assertEquals("Transfer successful", result);
        assertEquals(1500, source.getBalance(), 0.01);
        assertEquals(600, target.getBalance(), 0.01);
    }

    @Test
    void testHighValueTransferWithLowCreditScore() {

        String result = service.transfer(
                "ACC-1001", "ACC-1002", 700, 599);

        assertEquals(
                "Transaction denied: Credit score below 600 threshold for high-value requests.",
                result);

        assertEquals(2000, source.getBalance(), 0.01);
        assertEquals(100, target.getBalance(), 0.01);
    }

    @Test
    void testHighValueTransferWithApprovedCreditScore() {

        String result = service.transfer(
                "ACC-1001", "ACC-1002", 700, 600);

        assertEquals("Transfer successful", result);
        assertEquals(1300, source.getBalance(), 0.01);
        assertEquals(800, target.getBalance(), 0.01);
    }

    @Test
    void testTransferWithInvalidCreditScore() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.transfer(
                        "ACC-1001", "ACC-1002", 700, 299));

        assertEquals(
                "Invalid credit score. Score must be between 300 and 850.",
                exception.getMessage());

        assertEquals(2000, source.getBalance(), 0.01);
        assertEquals(100, target.getBalance(), 0.01);
    }
}
