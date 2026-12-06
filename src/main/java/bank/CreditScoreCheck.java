package bank;

public class CreditScoreCheck {

    public boolean isApproved(int score) {

        if (score < 0 || score > 850) {
            throw new IllegalArgumentException("Invalid credit score");
        }

        return false;
    }
}