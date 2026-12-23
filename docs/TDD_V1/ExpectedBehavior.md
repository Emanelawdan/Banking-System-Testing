<

# Expected Behavior – Client Credit Score Check

## Test Case Design

The test cases are designed using Equivalence Partitioning (EP) and Boundary Value Analysis (BVA).



The valid credit score range is 0 to 850, inclusive. The approval threshold is 600.

## Expected Behavior Table

| ID    | Input | Precondition | Technique | Expected                 | Actual  | Pass/Fail |
| ----- | ----- | ------------ | --------- | ------------------------ | ------- | --------- |
| TDD01 | -50   | None         | EP        | IllegalArgumentException | Pending | Pending   |
| TDD02 | -1    | None         | BVA       | IllegalArgumentException | Pending | Pending   |
| TDD03 | 0     | None         | BVA       | false                    | Pending | Pending   |
| TDD04 | 1     | None         | BVA       | false                    | Pending | Pending   |
| TDD05 | 300   | None         | EP        | false                    | Pending | Pending   |
| TDD06 | 599   | None         | BVA       | false                    | Pending | Pending   |
| TDD07 | 600   | None         | BVA       | true                     | Pending | Pending   |
| TDD08 | 601   | None         | BVA       | true                     | Pending | Pending   |
| TDD09 | 700   | None         | EP        | true                     | Pending | Pending   |
| TDD10 | 849   | None         | BVA       | true                     | Pending | Pending   |
| TDD11 | 850   | None         | BVA       | true                     | Pending | Pending   |
| TDD12 | 851   | None         | BVA       | IllegalArgumentException | Pending | Pending   |
| TDD13 | 900   | None         | EP        | IllegalArgumentException | Pending | Pending   |

## Output Definitions

- true: The client's credit score satisfies the approval requirement.
- false: The credit score is valid but does not satisfy the approval requirement.
- IllegalArgumentException: The credit score is outside the valid range.

Actual results and pass/fail statuses will be recorded after executing the JUnit tests