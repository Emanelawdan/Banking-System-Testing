package bank;

public class CreditScoreCheck {

    private static final int MIN_SCORE = 300;
    private static final int MAX_SCORE = 850;
    private static final int APPROVAL_THRESHOLD = 600;
    private static final double HIGH_VALUE_LIMIT = 500.0;

    private static final String INVALID_SCORE_MESSAGE =
            "Invalid credit score. Score must be between 300 and 850.";

    public boolean isApproved(int creditScore,
                              double amount,
                              String accountStatus) {

        if (isRestrictedAccount(accountStatus)) {
            return false;
        }

        validateCreditScore(creditScore);

        return amount <= HIGH_VALUE_LIMIT ||
                creditScore >= APPROVAL_THRESHOLD;
    }

    private boolean isRestrictedAccount(String accountStatus) {
        return "Closed".equals(accountStatus) ||
                "Suspended".equals(accountStatus);
    }

    private void validateCreditScore(int creditScore) {
        if (creditScore < MIN_SCORE || creditScore > MAX_SCORE) {
            throw new IllegalArgumentException(INVALID_SCORE_MESSAGE);
        }
    }
}