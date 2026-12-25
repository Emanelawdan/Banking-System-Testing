# TDD Cycle 3 – Minimum Credit Score Validation

## 1. Requirement

The minimum valid credit score is 300.

If the credit score is below 300, the method must throw an IllegalArgumentException.

The previously implemented Closed and Suspended account rejection behaviors must remain functional.

## 2. RED Phase

A new test case was introduced to verify that a credit score below the minimum valid value is rejected by throwing an exception.

### Test Code

```java
@Test
void shouldRejectCreditScoreBelowMinimum() {
    CreditScoreCheck check = new CreditScoreCheck();

    assertThrows(IllegalArgumentException.class,
            () -> check.isApproved(299, 700.0, "Verified"));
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

    return true;
}
```

The existing implementation only validated the account status. It did not validate the credit score.

Therefore, the newly introduced test failed because an IllegalArgumentException was expected, but no exception was thrown.

The two previously implemented account status tests continued to pass.

### RED Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 3 |
| Passed | 2 |
| Failed | 1 |

![Cycle 3 RED Phase](Screenshots/Cycle3_RED.png)

*Figure 1: Minimum credit score validation test failing before implementation.*

## 3. GREEN Phase

The minimum production code required to satisfy the failing test was implemented by introducing a credit score validation condition.

### Updated Production Code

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

The implementation now throws an IllegalArgumentException when the credit score is below 300.

The account status validation remains before credit score validation to preserve the required validation priority.

All three tests were executed again.

### GREEN Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 3 |
| Passed | 3 |
| Failed | 0 |

![Cycle 3 GREEN Phase](Screenshots/Cycle3_GREEN.png)

*Figure 2: All three tests passing after implementing minimum credit score validation.*

## 4. REFACTOR Phase

The production code was reviewed after all tests passed.

No additional refactoring was performed during this cycle.

The maximum credit score validation was intentionally left for the next cycle to follow the incremental TDD approach.

## 5. Cycle Conclusion

The third TDD cycle successfully introduced minimum credit score validation using exception testing.

All previously implemented behaviors remained functional, and all three tests passed successfully.