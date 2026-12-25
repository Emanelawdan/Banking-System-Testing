# TDD Cycle 4 – Maximum Credit Score Validation

## 1. Requirement

The maximum valid credit score is 850.

If the credit score exceeds 850, the method must throw an IllegalArgumentException.

All previously implemented account status and minimum credit score validation behaviors must remain functional.

## 2. RED Phase

A new test case was introduced to verify that a credit score above the maximum valid value causes an exception.

### Test Code

```java
@Test
void shouldRejectCreditScoreAboveMaximum() {
    CreditScoreCheck check = new CreditScoreCheck();

    assertThrows(IllegalArgumentException.class,
            () -> check.isApproved(851, 700.0, "Verified"));
}
```

### Existing Production Code

```java
public boolean isApproved(int creditScore,
                          double amount,
                          String accountStatus) {

    if ("Closed".equals(accountStatus) ||
            "Suspended".equals(accountStatus)) {
        return false;
    }

    if (creditScore < 300) {
        throw new IllegalArgumentException(
                "Invalid credit score. Score must be between 300 and 850."
        );
    }

    return true;
}
```

The existing implementation only validated the minimum credit score. Therefore, a credit score of 851 did not cause an exception.

The newly introduced test failed because an IllegalArgumentException was expected, but no exception was thrown.

The three previously implemented tests continued to pass.

### RED Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 4 |
| Passed | 3 |
| Failed | 1 |

![Cycle 4 RED Phase](Screenshots/Cycle4_RED.png)

*Figure 1: Maximum credit score validation test failing before implementation.*

## 3. GREEN Phase

The minimum production code required to satisfy the failing test was implemented by extending the existing credit score validation condition.

### Updated Production Code

```java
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
```

The implementation now validates both the minimum and maximum credit score limits.

All four tests were executed again to verify the newly implemented behavior and ensure that previously implemented functionality remained correct.

### GREEN Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 4 |
| Passed | 4 |
| Failed | 0 |

![Cycle 4 GREEN Phase](Screenshots/Cycle4_GREEN.png)

*Figure 2: All four tests passing after implementing maximum credit score validation.*

## 4. REFACTOR Phase

After all tests passed, the production code was reviewed to identify possible improvements.

The numeric values 300 and 850 were replaced with named constants to improve readability and maintainability.

### Refactored Production Code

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

### Refactoring Improvements

- Replaced hardcoded numeric values with meaningful named constants.
- Improved code readability.
- Improved maintainability by centralizing credit score limits.
- Preserved the existing functional behavior.
- Introduced no additional functionality.

All four tests were executed again after refactoring to confirm that the behavior remained unchanged.

### REFACTOR Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 4 |
| Passed | 4 |
| Failed | 0 |

![Cycle 4 REFACTOR Phase](Screenshots/Cycle4_REFACTOR.png)

*Figure 3: All four tests passing after extracting named constants.*

## 5. Cycle Conclusion

The fourth TDD cycle successfully completed credit score range validation.

The production code was subsequently refactored by extracting named constants without modifying its functional behavior.

All four tests passed after both the implementation and refactoring phases.