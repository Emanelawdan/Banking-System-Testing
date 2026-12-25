package strictTdd;

public class CreditScoreCheck {

    public boolean isApproved(int creditScore,
                              double amount,
                              String accountStatus) {

        return !"Closed".equals(accountStatus) &&
                !"Suspended".equals(accountStatus);
    }
}