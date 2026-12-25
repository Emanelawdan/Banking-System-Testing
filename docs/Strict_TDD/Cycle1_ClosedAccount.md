# TDD Cycle 1 – Closed Account Rejection

## 1. Requirement

A transaction requested by a client whose account status is Closed must be rejected.

The method must return false regardless of the client's credit score or transaction amount.

## 2. RED Phase

The first test case was written to verify that a Closed account is rejected.

### Test Code

```java
@Test
void shouldRejectClosedAccount() {
    CreditScoreCheck check = new CreditScoreCheck();

    assertFalse(check.isApproved(750, 700.0, "Closed"));
}
```

### Initial Production Code

```java
public boolean isApproved(int creditScore,
                          double amount,
                          String accountStatus) {
    return true;
}
```

The initial implementation returned true for every transaction. Therefore, the test failed because the expected result was false, while the actual result was true.

### RED Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 1 |
| Passed | 0 |
| Failed | 1 |

![Cycle 1 RED Phase](Screenshots/Cycle1_RED.png)

*Figure 1: Failing test before implementing Closed account rejection.*

## 3. GREEN Phase

The minimum production code required to satisfy the failing test was implemented.

### Updated Production Code

```java
public boolean isApproved(int creditScore,
                          double amount,
                          String accountStatus) {

    if ("Closed".equals(accountStatus)) {
        return false;
    }

    return true;
}
```

The implementation checks whether the account status is Closed. If the condition is satisfied, the transaction is rejected.

The test was executed again and passed successfully.

### GREEN Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 1 |
| Passed | 1 |
| Failed | 0 |

![Cycle 1 GREEN Phase](Screenshots/Cycle1_GREEN.png)

*Figure 2: Successful test after implementing Closed account rejection.*

## 4. REFACTOR Phase

The production code was reviewed after the test passed.

No refactoring was required because the implementation was simple, readable and contained no unnecessary duplication.

## 5. Cycle Conclusion

The first TDD cycle successfully implemented Closed account rejection. The behavior was introduced through a failing test, followed by the minimum production code required to make the test pass.