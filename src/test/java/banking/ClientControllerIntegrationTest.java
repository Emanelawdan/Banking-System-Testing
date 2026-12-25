package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ClientControllerIntegrationTest {

    // Mockito tests

    @Test
    void testDepositSuccessWithMock() {
        AccountService mockService = mock(AccountService.class);
        ClientController controller = new ClientController(mockService);

        when(mockService.processDeposit("ACC-1001", 200)).thenReturn(true);

        String message = controller.handleDeposit("ACC-1001", 200);

        assertEquals("Deposit successful", message);
        verify(mockService).processDeposit("ACC-1001", 200);
    }

    @Test
    void testDepositInvalidAmountWithMock() {
        AccountService mockService = mock(AccountService.class);
        ClientController controller = new ClientController(mockService);

        when(mockService.processDeposit("ACC-1001", -50)).thenReturn(false);

        String message = controller.handleDeposit("ACC-1001", -50);

        assertEquals("Deposit failed: Invalid amount or account closed", message);
        verify(mockService).processDeposit("ACC-1001", -50);
    }

    @Test
    void testDepositClosedAccountWithMock() {
        AccountService mockService = mock(AccountService.class);
        ClientController controller = new ClientController(mockService);

        when(mockService.processDeposit("ACC-9999", 100)).thenReturn(false);

        String message = controller.handleDeposit("ACC-9999", 100);

        assertEquals("Deposit failed: Invalid amount or account closed", message);
        verify(mockService).processDeposit("ACC-9999", 100);
    }

    // Real integration tests

    @Test
    void testRealDepositSuccess() {
        AccountService service = new AccountService();
        Account acc = new Account("ACC-1001", 1500, "Verified");
        service.addAccount(acc);
        ClientController controller = new ClientController(service);

        String message = controller.handleDeposit("ACC-1001", 100);

        assertEquals("Deposit successful", message);
        assertEquals(1600, acc.getBalance(), 0.0001);
    }

    @Test
    void testRealDepositZeroAmount() {
        AccountService service = new AccountService();
        Account acc = new Account("ACC-1001", 1500, "Verified");
        service.addAccount(acc);
        ClientController controller = new ClientController(service);

        String message = controller.handleDeposit("ACC-1001", 0);

        assertEquals("Deposit failed: Invalid amount or account closed", message);
        assertEquals(1500, acc.getBalance(), 0.0001);
    }

    @Test
    void testRealDepositClosedAccount() {
        AccountService service = new AccountService();
        Account closedAcc = new Account("ACC-1003", 500, "Closed");
        service.addAccount(closedAcc);
        ClientController controller = new ClientController(service);

        String message = controller.handleDeposit("ACC-1003", 100);

        assertEquals("Deposit failed: Invalid amount or account closed", message);
        assertEquals(500, closedAcc.getBalance(), 0.0001);
    }

    @Test
    void testRealWithdrawSuccessAndFailures() {
        AccountService service = new AccountService();
        Account verifiedAcc = new Account("ACC-1001", 1500, "Verified");
        Account suspendedAcc = new Account("ACC-1002", 800, "Suspended");
        Account closedAcc = new Account("ACC-1003", 500, "Closed");
        service.addAccount(verifiedAcc);
        service.addAccount(suspendedAcc);
        service.addAccount(closedAcc);
        ClientController controller = new ClientController(service);

        assertEquals("Withdrawal successful", controller.handleWithdrawal("ACC-1001", 300));
        assertEquals(1200, verifiedAcc.getBalance(), 0.0001);

        assertEquals("Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount",
                controller.handleWithdrawal("ACC-1002", 50));
        assertEquals(800, suspendedAcc.getBalance(), 0.0001);

        assertEquals("Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount",
                controller.handleWithdrawal("ACC-1003", 50));
        assertEquals(500, closedAcc.getBalance(), 0.0001);
    }

    @Test
    void testRealTransferSuccessAndOverLimit() {
        AccountService service = new AccountService();
        Account source = new Account("ACC-1001", 1500, "Verified");
        Account target = new Account("ACC-1004", 200, "Verified");
        service.addAccount(source);
        service.addAccount(target);
        ClientController controller = new ClientController(service);

        assertEquals("Transfer successful", controller.handleTransfer("ACC-1001", "ACC-1004", 400));
        assertEquals(1100, source.getBalance(), 0.0001);
        assertEquals(600, target.getBalance(), 0.0001);

        assertEquals("Transfer failed: Check status, balance, or transfer limit ($1000.0)",
                controller.handleTransfer("ACC-1001", "ACC-1004", 1001));
        assertEquals(1100, source.getBalance(), 0.0001);
        assertEquals(600, target.getBalance(), 0.0001);
    }
}