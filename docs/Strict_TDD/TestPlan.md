# Test Plan – Client Credit Score Check

## 1. Objective

The objective is to verify the correctness of the Client Credit Score Check feature using Test-Driven Development (TDD).

The feature is developed incrementally by introducing individual test cases, implementing the minimum required production code, and refactoring when necessary.

## 2. Testing Environment

| Item | Description |
|---|---|
| Programming Language | Java |
| Testing Framework | JUnit 5 |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |
| Testing Methodology | Test-Driven Development |
| Class Under Test | CreditScoreCheck |
| Test Class | CreditScoreCheckTest |

## 3. Test Cases

| Test ID | Description | Credit Score | Amount | Account Status | Expected Result |
|---|---|---:|---:|---|---|
| TDD01 | Reject Closed account | 750 | 700.00 | Closed | false |
| TDD02 | Reject Suspended account | 750 | 700.00 | Suspended | false |
| TDD03 | Reject score below minimum | 299 | 700.00 | Verified | Exception |
| TDD04 | Reject score above maximum | 851 | 700.00 | Verified | Exception |
| TDD05 | Reject high-value transaction below approval threshold | 599 | 700.00 | Verified | false |
| TDD06 | Approve high-value transaction at approval threshold | 600 | 700.00 | Verified | true |
| TDD07 | Approve low-value transaction at amount threshold | 400 | 500.00 | Verified | true |
| TDD08 | Closed account rejection takes priority over invalid score | 299 | 700.00 | Closed | false |
| TDD09 | Suspended account rejection takes priority over invalid score | 851 | 700.00 | Suspended | false |
| TDD10 | Accept minimum valid credit score | 300 | 200.00 | Verified | true |
| TDD11 | Accept maximum valid credit score | 850 | 200.00 | Verified | true |
| TDD12 | Accept score immediately above minimum | 301 | 200.00 | Verified | true |
| TDD13 | Accept score immediately below maximum | 849 | 200.00 | Verified | true |
| TDD14 | Approve high-value transaction above approval threshold | 601 | 700.00 | Verified | true |
| TDD15 | Approve transaction immediately below amount threshold | 400 | 499.99 | Verified | true |
| TDD16 | Reject transaction immediately above amount threshold with insufficient score | 400 | 500.01 | Verified | false |
| TDD17 | Verify invalid credit score exception message | 299 | 700.00 | Verified | Exception with expected message |

## 4. TDD Execution Plan

| Cycle | Behavior | Test Case |
|---|---|---|
| Cycle 1 | Closed account rejection | TDD01 |
| Cycle 2 | Suspended account rejection | TDD02 |
| Cycle 3 | Minimum credit score validation | TDD03 |
| Cycle 4 | Maximum credit score validation | TDD04 |
| Cycle 5 | High-value transaction rejection | TDD05 |
| Additional Verification | Approval behavior, boundary values, validation priority and exception message | TDD06–TDD17 |

## 5. Testing Techniques

- Equivalence Partitioning
- Boundary Value Analysis
- Exception Testing
- Validation Priority Testing
- Regression Testing

## 6. Pass Criteria

A test case passes when the actual result matches its expected result.

For exception test cases, the expected exception type must be thrown. The exception message is also verified in TDD17.

After each implementation or refactoring step, previously implemented tests are executed to ensure existing functionality remains correct.

## 7. Completion Criteria

- All 17 credit score unit tests pass.
- All existing credit score integration tests pass.
- The complete project regression test suite passes.
- No unexpected failures or errors are introduced.