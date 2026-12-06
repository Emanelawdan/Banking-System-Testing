# Test Plan – Client Credit Score Check

## 1. Objective

Develop and test a Client Credit Score Check feature for the banking system using Test-Driven Development (TDD).

## 2. Scope

The feature evaluates a client's credit score to determine eligibility for loan approval.

## 3. Functional Requirements

- The credit score must be an integer.
- The valid credit score range is 0 to 850, inclusive.
- Scores from 0 to 599 are rejected.
- Scores from 600 to 850 are approved.
- Scores outside the valid range produce an IllegalArgumentException.

## 4. Testing Methodology

The feature will be developed using the following TDD stages:

- Red: Write and execute failing tests before implementing the functionality.
- Green: Implement the minimum code required to pass the tests.
- Refactor: Improve code quality without changing its behavior.

## 5. Testing Techniques

- Equivalence Partitioning (EP).
- Boundary Value Analysis (BVA).
- Unit Testing.
- Integration Testing.

## 6. Testing Environment

- Programming language: Java 21.
- Testing framework: JUnit 5.
- Build tool: Maven.
- Version control: Git and GitHub.

## 7. Acceptance Criteria

- All valid credit scores are evaluated correctly.
- Invalid credit scores produce the expected exception.
- All boundary values are handled correctly.
- All 13 planned unit test cases pass after implementation.
- Integration tests pass.
- Test execution evidence and Git history demonstrate the TDD process.

## 8. Test Deliverables

- Expected behavior table.
- JUnit test code.
- Stub implementation.
- Full implementation.
- Test execution screenshots.
- Integration tests.
- TDD summary report.