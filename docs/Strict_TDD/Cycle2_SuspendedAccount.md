# TDD Cycle 2 – Suspended Account Rejection

## 1. Requirement

A transaction requested by a client whose account status is Suspended must be rejected, regardless of the client's credit score or transaction amount.

The previously implemented Closed account rejection must remain functional.

## 2. RED Phase

A new test case was introduced to verify that transactions from Suspended accounts are rejected.

### Test Code

```java
@Test
void shouldRejectSuspendedAccount() {
    CreditScoreCheck check = new CreditScoreCheck();

    assertFalse(check.isApproved(750, 700.0, "Suspended"));
}
```

### Existing Production Code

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

The existing implementation only rejected Closed accounts. Therefore, the newly introduced test failed because the expected result was false, while the actual result was true.

The previously implemented Closed account test continued to pass.

### RED Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 2 |
| Passed | 1 |
| Failed | 1 |

![Cycle 2 RED Phase](Screenshots/Cycle2_RED.png)

*Figure 1: Suspended account test failure before implementing the new requirement.*

## 3. GREEN Phase

The minimum production code required to satisfy the new test was implemented by extending the existing account status condition.

### Updated Production Code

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

The implementation now rejects transactions when the account status is either Closed or Suspended.

Both tests were executed again to verify the new behavior and ensure that the previously implemented functionality remained correct.

### GREEN Phase Results

| Metric | Result |
|---|---:|
| Tests executed | 2 |
| Passed | 2 |
| Failed | 0 |

![Cycle 2 GREEN Phase](Screenshots/Cycle2_GREEN.png)

*Figure 2: Both account status rejection tests passing successfully.*

## 4. REFACTOR Phase

The updated production code was reviewed after both tests passed.

No additional refactoring was required because both restricted account statuses were handled using a single readable condition without duplicated rejection logic.

## 5. Cycle Conclusion

The second TDD cycle successfully introduced Suspended account rejection while preserving the previously implemented Closed account rejection.

Both tests passed, allowing development to proceed to the next requirement.