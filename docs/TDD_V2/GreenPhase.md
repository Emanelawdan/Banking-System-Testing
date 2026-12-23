
# GREEN Phase – Client Credit Score Check

## Objective

Implement the updated credit score requirements until all
28 predefined JUnit test cases pass.

## Implementation Increments

### Increment 1 – Account Status and Credit Score Validation

- Reject Closed and Suspended accounts immediately.
- Validate the credit score range of 300 to 850.
- Throw IllegalArgumentException with the required message
  for invalid credit scores.

### Increment 2 – Transaction Approval Logic

- Permit low-to-medium value transactions up to $500
  for eligible accounts with valid credit scores.
- Approve high-value transactions when the credit score
  is at least 600.
- Reject high-value transactions when the credit score
  is below 600.

## Test Execution Results

| Stage | Total | Passed | Failed | Pass Rate |
|---|---:|---:|---:|---:|
| Stub implementation | 28 | 11 | 17 | 39.29% |
| Input validation | 28 | 17 | 11 | 60.71% |
| Full implementation | 28 | 28 | 0 | 100% |


## Testing Evidence

### Validation Increment

![Validation Results](screenshots/greenphase.png)

### Full Implementation

![GREEN Phase Results](screenshots/finalgreenphase.png)
## Conclusion

All 28 predefined unit tests passed without changing their
expected results.

The GREEN phase was successfully completed. The implementation
is ready for refactoring and banking integration.
