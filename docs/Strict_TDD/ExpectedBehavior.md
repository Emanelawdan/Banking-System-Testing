# Expected Behavior – Client Credit Score Check

## 1. Feature Description

The Client Credit Score Check feature determines whether a transaction is approved based on the client's account status, credit score and transaction amount.

The feature is developed using Test-Driven Development (TDD), following the incremental RED–GREEN–REFACTOR cycle.

## 2. Input Parameters

| Parameter | Data Type | Description |
|---|---|---|
| creditScore | int | Client's credit score |
| amount | double | Requested transaction amount |
| accountStatus | String | Current account status |

## 3. Expected Behavior

| Condition | Expected Result |
|---|---|
| Account status is Closed | Return false |
| Account status is Suspended | Return false |
| Credit score below 300 | Throw IllegalArgumentException |
| Credit score above 850 | Throw IllegalArgumentException |
| Verified account, valid credit score, amount ≤ 500 | Return true |
| Verified account, amount > 500, valid credit score below 600 | Return false |
| Verified account, amount > 500, valid credit score ≥ 600 | Return true |

## 4. Validation Priority

The validation rules are evaluated in the following order:

1. Account status validation.
2. Credit score range validation.
3. High-value transaction validation.
4. Transaction approval.

Closed and Suspended accounts are rejected immediately, regardless of the credit score.

## 5. Boundary Values

The following boundary values are considered during testing:

| Parameter | Boundary Values |
|---|---|
| Minimum credit score | 299, 300, 301 |
| Maximum credit score | 849, 850, 851 |
| Credit score approval threshold | 599, 600, 601 |
| High-value transaction threshold | 499.99, 500.00, 500.01 |

## 6. Expected Exception Message

For an invalid credit score, the following exception message is expected:

`Invalid credit score. Score must be between 300 and 850.`

## 7. Development Approach

Each new behavior is introduced through an individual test case. Production code is incrementally implemented to satisfy failing tests, followed by refactoring where necessary and regression testing to ensure previously implemented behaviors remain correct.