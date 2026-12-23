
# Test Plan – Client Credit Score Check

## 1. Objective

Develop and test the Client Credit Score Check feature using
Test-Driven Development according to the updated project guidelines.

## 2. Input Parameters

| Parameter | Data Type | Description |
|---|---|---|
| creditScore | int | Client credit score |
| amount | double | Transaction amount |
| accountStatus | String | Current account status |

## 3. Functional Requirements

- Closed and Suspended accounts must be rejected immediately.
- The valid credit score range is 300 to 850, inclusive.
- Invalid credit scores must throw an IllegalArgumentException.
- Verified accounts with valid credit scores satisfy the credit
  eligibility check for transactions up to $500.
- Transactions above $500 require a credit score of at least 600.
- High-value transactions with credit scores below 600 must be rejected.

## 4. Required Messages

Invalid credit score:

Invalid credit score. Score must be between 300 and 850.

High-value transaction rejection:

Transaction denied: Credit score below 600 threshold for high-value requests.

## 5. Testing Methodology

- Red: Write tests before implementation and execute them
  against a stub to demonstrate failures.
- Green: Implement the required functionality until all tests pass.
- Refactor: Improve the code without changing its behavior
  and rerun the tests.

## 6. Testing Techniques

- Equivalence Partitioning.
- Boundary Value Analysis.
- Unit Testing.
- Integration Testing.
- Regression Testing.

## 7. Testing Environment

- Java 21
- JUnit 5
- Maven
- IntelliJ IDEA
- Git and GitHub

## 8. Acceptance Criteria

- Account status restrictions are correctly applied.
- Credit score boundaries are correctly handled.
- Transaction amount boundaries are correctly handled.
- Approval and rejection conditions are correctly implemented.
- Required exception and rejection messages are verified.
- All planned tests pass after implementation.
- The credit score feature is integrated with the banking system.

## 9. Scope and Assumptions

Other banking components handle invalid transaction amounts,
insufficient balance and transfer limits.

Unverified account handling and rejection message delivery
will be confirmed during integration.

## 10. Deliverables

- Test plan.
- Expected behavior table.
- JUnit test cases.
- Stub implementation.
- Full implementation.
- RED, GREEN and REFACTOR test evidence.
- Integration test results.
- TDD summary report.
