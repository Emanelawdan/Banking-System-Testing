package banking;

import bank.CreditScoreCheck;

public class CreditCheckedTransferService {

    private final AccountService accountService;
    private final ClientController controller;
    private final CreditScoreCheck creditScoreCheck;

    public CreditCheckedTransferService(AccountService accountService) {
        this.accountService = accountService;
        this.controller = new ClientController(accountService);
        this.creditScoreCheck = new CreditScoreCheck();
    }

    public String transfer(String sourceAccNo,
                           String targetAccNo,
                           double amount,
                           int creditScore) {

        Account source = accountService.findAccount(sourceAccNo);
        Account target = accountService.findAccount(targetAccNo);

        if (source == null || target == null) {
            return "Transfer failed: Account not found";
        }

        if (!"Verified".equals(source.getStatus())) {
            return "Transfer failed: Account is not Verified";
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            return "Transfer failed: Invalid amount";
        }

        boolean approved = creditScoreCheck.isApproved(
                creditScore,
                amount,
                source.getStatus()
        );

        if (!approved) {
            return "Transaction denied: Credit score below 600 threshold for high-value requests.";
        }

        return controller.handleTransfer(
                sourceAccNo, targetAccNo, amount);
    }
}