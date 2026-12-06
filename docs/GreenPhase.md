# GREEN Phase – Client Credit Score Check

## Objective

Implement the functionality required to satisfy the previously defined JUnit test cases.

## Implementation Process

The implementation was completed in two increments.

### Increment 1 – Input Validation

Input validation was implemented to detect credit scores outside the valid range of 0 to 850.

After executing the test suite, eight tests passed and five tests failed. The remaining failures were related to the missing approval threshold logic.

### Increment 2 – Approval Threshold

The approval logic was implemented to approve valid credit scores greater than or equal to 600 and reject valid scores below 600.

## Test Execution Results

| Implementation Stage | Total | Passed | Failed | Pass Rate |
|---|---:|---:|---:|---:|
| Stub implementation | 13 | 4 | 9 | 30.77% |
| Input validation | 13 | 8 | 5 | 61.54% |
| Full implementation | 13 | 13 | 0 | 100% |

## Testing Evidence

### Input Validation


![Input Validation Results](screenshots/Green_InputValidation.jpeg)

### Full Implementation

![GREEN Phase Results](screenshots/Green.jpeg)

## Conclusion

All 13 predefined test cases passed after implementing the required functionality. The feature satisfies the defined requirements and correctly handles valid, invalid and boundary credit scores.

The GREEN phase was successfully achieved, and the implementation is ready for refactoring.