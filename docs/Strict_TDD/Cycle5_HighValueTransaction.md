# TDD Cycle 5 – High-Value Transaction Rejection

## 1. Requirement

Transactions with an amount greater than 500 require a minimum credit score of 600.

If a Verified client requests a transaction exceeding 500 and has a credit score below 600, the transaction must be rejected.

All previously implemented account status and credit score validation behaviors must remain functional.

## 2. RED Phase

A new test case was introduced to verify that a high-value transaction is rejected when the client's credit score is below the required approval threshold.

### Test Code

```java
@Test
void shouldRejectHighValueTransactionWithLowCreditScore() {
    CreditScoreCheck check = new CreditScoreCheck();

    assertFalse(check.isApproved(599, 700.0, "Verified"));
}
```

### Existing Production Code

```java
public class CreditScoreCheck {

    private static final int MIN_SCORE = 300;
    private static final int MAX_SCORE = 850;

    public boolean isApproved(int creditScore,
                              double amount,
                              String accountStatus) {

        if ("Closed".equals(accountStatus) ||
                "Suspended".equals(accountStatus)) {
            return false;
        }

        if (creditScore < MIN_SCORE ||
                creditScore > MAX_SCORE) {
            throw new IllegalArgumentException(
                    "Invalid credit score. Score must be between 300 and 850."
            );
        }

        return true;
    }
}
```

The existing implementation validated the account status and credit score range but did not consider the transaction amount or the minimum approval threshold.

Therefore, the newly introduced test failed because the expected result was false, while the actual result was true.

The four previously implemented tests continued to pass.

### RED Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 5 |
| Passed | 4 |
| Failed | 1 |

![Cycle 5 RED Phase](Screenshots/Cycle5_RED.png)

*Figure 1: High-value transaction rejection test failing before implementation.*

## 3. GREEN Phase

The minimum production code required to satisfy the failing test was implemented by introducing a condition that checks both the transaction amount and the client's credit score.

### Updated Production Code

```java
public class CreditScoreCheck {

    private static final int MIN_SCORE = 300;
    private static final int MAX_SCORE = 850;

    public boolean isApproved(int creditScore,
                              double amount,
                              String accountStatus) {

        if ("Closed".equals(accountStatus) ||
                "Suspended".equals(accountStatus)) {
            return false;
        }

        if (creditScore < MIN_SCORE ||
                creditScore > MAX_SCORE) {
            throw new IllegalArgumentException(
                    "Invalid credit score. Score must be between 300 and 850."
            );
        }

        if (amount > 500 && creditScore < 600) {
            return false;
        }

        return true;
    }
}
```

The newly introduced condition rejects transactions when both of the following conditions are satisfied:

- The transaction amount is greater than 500.
- The client's credit score is below 600.

All five tests were executed again to verify the newly implemented behavior and ensure that the previously implemented functionality remained correct.

### GREEN Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 5 |
| Passed | 5 |
| Failed | 0 |

![Cycle 5 GREEN Phase](Screenshots/Cycle5_GREEN.png)

*Figure 2: All five tests passing after implementing high-value transaction rejection.*

## 4. REFACTOR Phase

After all tests passed, the production code was reviewed to identify possible improvements.

The hardcoded transaction amount limit and credit score approval threshold were replaced with named constants.

### Refactored Production Code

```java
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

        if (creditScore < MIN_SCORE ||
                creditScore > MAX_SCORE) {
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
```

### Refactoring Improvements

- Replaced hardcoded transaction approval values with meaningful named constants.
- Improved the readability of the transaction approval condition.
- Centralized the credit score and transaction amount thresholds.
- Preserved all previously implemented functional behaviors.
- Introduced no additional functionality.

All five tests were executed again after refactoring.

### REFACTOR Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 5 |
| Passed | 5 |
| Failed | 0 |

![Cycle 5 REFACTOR Phase](Screenshots/Cycle5_REFACTOR.png)

*Figure 3: All five tests passing after extracting transaction approval constants.*

## 5. Cycle Conclusion

The fifth TDD cycle successfully introduced high-value transaction rejection based on the client's credit score.

The production code was subsequently refactored to improve readability and maintainability without changing its functional behavior.

All five tests passed successfully after both the implementation and refactoring phases.

The implementation was ready for additional approval, boundary value, and validation priority verification.