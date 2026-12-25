package strictTdd;

public class CreditScoreCheck {

    public boolean isApproved(int creditScore,
                              double amount,
                              String accountStatus) {

        if ("Closed".equals(accountStatus) ||
                "Suspended".equals(accountStatus)) {
            return false;
        }

        if (creditScore < 300 || creditScore > 850) {
            throw new IllegalArgumentException(
                    "Invalid credit score. Score must be between 300 and 850."
            );
        }

        return true;
    }
}