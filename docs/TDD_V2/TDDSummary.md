
# Section E – Test-Driven Development (TDD)

## 1. Introduction

The objective of this section was to develop a Client Credit
Score Check feature for the banking system using Test-Driven
Development (TDD).

The feature determines transaction eligibility based on the
client's credit score, transaction amount and account status.

## 2. Requirements Analysis

The initial TDD cycle evaluated credit scores independently.
After receiving the updated project guidelines, a second
TDD cycle was performed to accommodate the new requirements.

The updated feature considers:

- Account status restrictions.
- Valid credit score range of 300 to 850.
- High-value transaction threshold of $500.
- Minimum credit score of 600 for high-value transactions.
- Required exception and transaction rejection messages.

## 3. Test Case Design

A total of 28 unit test cases were designed before implementing
the updated functionality.

Equivalence Partitioning and Boundary Value Analysis were used
to select representative inputs and important boundary values.

Combinations of account status, credit score and transaction
amount were also tested, including account status guard priority.

## 4. RED Phase

The JUnit tests were written before the updated implementation.
A temporary stub was created that returned false for every input.

The initial execution produced 11 passing tests and 17 failing
tests. These failures demonstrated that the test suite could
detect missing validation and approval functionality.

## 5. GREEN Phase

The implementation was completed in two increments.

First, account status restrictions and credit score validation
were implemented. This increased the number of passing tests
from 11 to 17.

Next, transaction amount and credit score approval logic were
implemented. All 28 unit tests then passed successfully.

## 6. REFACTOR Phase

The implementation was improved without changing its expected
functional behavior.

The refactoring included:

- Replacing magic numbers with named constants.
- Extracting account status validation into a separate method.
- Extracting credit score validation into a separate method.
- Simplifying the approval conditions.
- Defining the exception message as a constant.

All 28 unit tests continued to pass after refactoring.

## 7. Banking Integration

The credit score feature was connected to the existing banking
components using CreditCheckedTransferService.

The integration reused Account, AccountService and
ClientController without modifying their original implementations.

Four integration tests verified successful transfers, rejected
transfers, invalid credit scores and account balance updates.

## 8. Final Test Results

| Stage | Total | Passed | Failed | Pass Rate |
|---|---:|---:|---:|---:|
| RED – Stub | 28 | 11 | 17 | 39.29% |
| GREEN – Validation | 28 | 17 | 11 | 60.71% |
| GREEN – Full Implementation | 28 | 28 | 0 | 100% |
| REFACTOR | 28 | 28 | 0 | 100% |
| Integration | 4 | 4 | 0 | 100% |
| Final Maven Run | 32 | 32 | 0 | 100% |

Final Maven build result: BUILD SUCCESS.

## 9. Lessons Learned

Test-Driven Development helped establish the expected behavior
before writing the implementation.

The failing tests guided implementation priorities, while
regression testing provided confidence that refactoring did
not break previously tested functionality.

The updated project requirements also demonstrated how TDD
supports changes in software requirements through additional
development cycles.

Git was used to preserve the chronological development history
and document each implementation stage.

## 10. Limitations

The feature was integrated at the banking service level.
Connecting CreditCheckedTransferService to the final GUI
requires coordination with the other team members.

Additional banking rules, such as cumulative daily transfer
limits, remain the responsibility of the relevant banking
components.

## 11. Conclusion

The Client Credit Score Check was successfully developed using
the Red-Green-Refactor methodology.

All 28 unit tests and four integration tests passed.

The final implementation satisfies the tested credit score
requirements and is ready for integration into the team's
complete banking application.
