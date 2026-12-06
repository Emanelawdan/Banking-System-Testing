
package bank;

public class CreditScoreCheck {

    private static final int MIN_SCORE = 0;
    private static final int MAX_SCORE = 850;
    private static final int APPROVAL_THRESHOLD = 600;

    public boolean isApproved(int score) {

        validateScore(score);

        return score >= APPROVAL_THRESHOLD;
    }

    private void validateScore(int score) {

        if (score < MIN_SCORE || score > MAX_SCORE) {
            throw new IllegalArgumentException("Invalid credit score");
        }
    }
}
