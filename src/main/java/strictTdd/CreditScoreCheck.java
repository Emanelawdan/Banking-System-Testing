package strictTdd;

public class CreditScoreCheck {

    private static final int MIN_SCORE = 300;
    private static final int MAX_SCORE = 850;
    private static final int APPROVAL_THRESHOLD = 600;
    private static final double HIGH_VALUE_LIMIT = 500.0;

    public boolean isApproved(int creditScore,
                              double amount,
                              String accountStatus) {

        if ("Closed".equals(accountStatus) ||
                "Suspended".equals(accountStatus)) {
            return false;
        }

        if (creditScore < MIN_SCORE || creditScore > MAX_SCORE) {
            throw new IllegalArgumentException(
                    "Invalid credit score. Score must be between 300 and 850."
            );
        }

        if (amount > HIGH_VALUE_LIMIT &&
                creditScore < APPROVAL_THRESHOLD) {
            return false;
        }

        return true;
    }
}