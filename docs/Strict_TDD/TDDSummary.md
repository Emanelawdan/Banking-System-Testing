# Test-Driven Development Summary

## 1. Introduction

Test-Driven Development (TDD) was applied to implement the Client Credit Score Check feature within the Banking System.

The feature was developed incrementally by introducing one test at a time, implementing the minimum production code required to satisfy the failing test, and refactoring the implementation when necessary.

The development process followed the RED–GREEN–REFACTOR methodology.

## 2. TDD Development Approach

The following approach was followed throughout the implementation:

1. Identify the next required behavior.
2. Write a test case before implementing that behavior.
3. Execute the tests and observe the expected failure when the behavior is not implemented.
4. Implement the minimum production code required to satisfy the failing test.
5. Execute all existing feature tests to ensure they pass.
6. Review the production code and refactor when an improvement is identified.
7. Repeat the process for the next required behavior.

Additional verification tests were introduced incrementally after the main implementation was completed.

## 3. TDD Cycles Summary

| Cycle | Implemented or verified behavior | RED | GREEN / Verification | Refactoring |
|---|---|---|---|---|
| 1 | Closed account rejection | 0/1 | 1/1 | Not required |
| 2 | Suspended account rejection | 1/2 | 2/2 | Not required |
| 3 | Minimum credit score validation | 2/3 | 3/3 | Not required |
| 4 | Maximum credit score validation | 3/4 | 4/4 | Extracted credit score limits |
| 5 | High-value transaction rejection | 4/5 | 5/5 | Extracted approval thresholds |
| 6 | High-value transaction approval | Not required | 6/6 | Not required |
| 7 | Low-value transaction approval | Not required | 7/7 | Not required |
| 8 | Additional boundary and validation priority verification | Not required | 17/17 | Not required |

The first five cycles introduced new production behaviors through failing tests.

The remaining verification tests passed immediately because the required behaviors were already supported by the existing implementation.

No unnecessary production code modifications or artificial test failures were introduced.

## 4. Refactoring Summary

Two refactoring operations were performed during the development process.

### Cycle 4 – Credit Score Limits

The hardcoded minimum and maximum credit score values were replaced with named constants.

```java
private static final int MIN_SCORE = 300;
private static final int MAX_SCORE = 850;
```

### Cycle 5 – Transaction Approval Thresholds

The hardcoded credit score approval threshold and high-value transaction limit were replaced with named constants.

```java
private static final int APPROVAL_THRESHOLD = 600;
private static final double HIGH_VALUE_LIMIT = 500.0;
```

Both refactoring operations improved code readability and maintainability without modifying the implemented functional behavior.

All existing feature tests were executed successfully after each refactoring operation.

## 5. Final Production Code

File location:

`src/main/java/bank/CreditScoreCheck.java`

```java
package bank;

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

## 6. Final Unit Test Suite

File location:

`src/test/java/bank/CreditScoreCheckTest.java`

The final unit test suite consists of 17 individual JUnit test cases covering:

- Closed and Suspended account rejection.
- Invalid credit score validation.
- High-value transaction rejection and approval.
- Low-value transaction approval.
- Credit score boundary values.
- Transaction amount boundary values.
- Account status validation priority.
- Exception message verification.

### Final Unit Test Results

| Metric | Result |
|---|---:|
| Total unit tests | 17 |
| Passed | 17 |
| Failed | 0 |
| Test pass rate | 100% |

![Final Unit Test Results](Screenshots/Cycle8_ExceptionMessage_VERIFICATION.png)

*Figure 1: Final Credit Score Check unit test suite execution.*

## 7. Regression Testing

Throughout the TDD development process, previously implemented feature tests were executed again whenever new functionality was introduced or refactoring was performed.

After completing the implementation, the complete banking system test suite was also executed successfully using Maven.

No regression failures were detected by the executed automated tests.

## 8. Documentation

The development process is documented in the following files:

- [Expected Behavior](ExpectedBehavior.md)
- [Test Plan](TestPlan.md)
- [Cycle 1 – Closed Account Rejection](Cycle1_ClosedAccount.md)
- [Cycle 2 – Suspended Account Rejection](Cycle2_SuspendedAccount.md)
- [Cycle 3 – Minimum Credit Score Validation](Cycle3_MinimumCreditScore.md)
- [Cycle 4 – Maximum Credit Score Validation](Cycle4_MaximumCreditScore.md)
- [Cycle 5 – High-Value Transaction Rejection](Cycle5_HighValueTransaction.md)
- [Additional Boundary and Requirement Verification](BoundaryVerification.md)

## 9. Conclusion

The Client Credit Score Check feature was successfully developed using an incremental Test-Driven Development approach.

The implementation was guided by individual test cases, with production code introduced only when required to satisfy failing tests.

Refactoring was performed when meaningful improvements were identified, while additional verification tests confirmed the implemented approval rules, boundary values, validation priority, and exception handling.

