# RED Phase – Client Credit Score Check

## Objective

Execute the predefined JUnit test cases against a stub implementation to demonstrate that the tests detect missing functionality before the actual implementation is developed.

## Stub Implementation

The isApproved() method temporarily returns false for every input without performing credit score validation or checking the approval threshold.

## Test Execution Summary

| Metric | Result |
|---|---:|
| Total test cases | 13 |
| Passed | 4 |
| Failed | 9 |
| Pass rate | 30.77% |
| Fail rate | 69.23% |

## Test Results

| ID | Input | Expected | Actual | Status |
|---|---:|---|---|---|
| TDD01 | -50 | IllegalArgumentException | false | Fail |
| TDD02 | -1 | IllegalArgumentException | false | Fail |
| TDD03 | 0 | false | false | Pass |
| TDD04 | 1 | false | false | Pass |
| TDD05 | 300 | false | false | Pass |
| TDD06 | 599 | false | false | Pass |
| TDD07 | 600 | true | false | Fail |
| TDD08 | 601 | true | false | Fail |
| TDD09 | 700 | true | false | Fail |
| TDD10 | 849 | true | false | Fail |
| TDD11 | 850 | true | false | Fail |
| TDD12 | 851 | IllegalArgumentException | false | Fail |
| TDD13 | 900 | IllegalArgumentException | false | Fail |

## Failure Analysis

- Five approval tests failed because the approval threshold logic was not implemented.
- Four invalid-score tests failed because input validation was not implemented.
- Four rejection tests passed because the stub returned false, which matched their expected behavior.

## Conclusion

The RED phase successfully demonstrated that the test suite detects missing functionality. The observed failures are intentional and identify the requirements that must be satisfied during the GREEN phase.

# RED Phase – Client Credit Score Check

## Objective

Execute the predefined JUnit test cases against a stub implementation to demonstrate that the tests detect missing functionality before the actual implementation is developed.

## Stub Implementation

The isApproved() method temporarily returns false for every input without performing credit score validation or checking the approval threshold.

## Test Execution Summary

| Metric | Result |
|---|---:|
| Total test cases | 13 |
| Passed | 4 |
| Failed | 9 |
| Pass rate | 30.77% |
| Fail rate | 69.23% |

## Test Results

| ID | Input | Expected | Actual | Status |
|---|---:|---|---|---|
| TDD01 | -50 | IllegalArgumentException | false | Fail |
| TDD02 | -1 | IllegalArgumentException | false | Fail |
| TDD03 | 0 | false | false | Pass |
| TDD04 | 1 | false | false | Pass |
| TDD05 | 300 | false | false | Pass |
| TDD06 | 599 | false | false | Pass |
| TDD07 | 600 | true | false | Fail |
| TDD08 | 601 | true | false | Fail |
| TDD09 | 700 | true | false | Fail |
| TDD10 | 849 | true | false | Fail |
| TDD11 | 850 | true | false | Fail |
| TDD12 | 851 | IllegalArgumentException | false | Fail |
| TDD13 | 900 | IllegalArgumentException | false | Fail |

## Failure Analysis

- Five approval tests failed because the approval threshold logic was not implemented.
- Four invalid-score tests failed because input validation was not implemented.
- Four rejection tests passed because the stub returned false, which matched their expected behavior.

## Conclusion

The RED phase successfully demonstrated that the test suite detects missing functionality. The observed failures are intentional and identify the requirements that must be satisfied during the GREEN phase


## Test Execution Evidence

![RED Phase Results](screenshots/Red.jpeg)