
# Expected Behavior – Client Credit Score Check V2

## Test Cases

| ID | Credit Score | Amount ($) | Account Status | Technique | Expected | Actual | Pass/Fail |
|---|---:|---:|---|---|---|---|---|
| TDD01 | 200 | 700 | Verified | EP | Exception | Exception | Pass |
| TDD02 | 299 | 700 | Verified | BVA | Exception | Exception | Pass |
| TDD03 | 300 | 700 | Verified | BVA | false | false | Pass |
| TDD04 | 301 | 700 | Verified | BVA | false | false | Pass |
| TDD05 | 599 | 700 | Verified | BVA | false | false | Pass |
| TDD06 | 600 | 700 | Verified | BVA | true | true | Pass |
| TDD07 | 601 | 700 | Verified | BVA | true | true | Pass |
| TDD08 | 849 | 700 | Verified | BVA | true | true | Pass |
| TDD09 | 850 | 700 | Verified | BVA | true | true | Pass |
| TDD10 | 851 | 700 | Verified | BVA | Exception | Exception | Pass |
| TDD11 | 900 | 700 | Verified | EP | Exception | Exception | Pass |
| TDD12 | 400 | 200 | Verified | EP | true | true | Pass |
| TDD13 | 400 | 700 | Verified | EP | false | false | Pass |
| TDD14 | 750 | 700 | Verified | EP | true | true | Pass |
| TDD15 | 400 | 499.99 | Verified | BVA | true | true | Pass |
| TDD16 | 400 | 500.00 | Verified | BVA | true | true | Pass |
| TDD17 | 400 | 500.01 | Verified | BVA | false | false | Pass |
| TDD18 | 750 | 499.99 | Verified | BVA | true | true | Pass |
| TDD19 | 750 | 500.00 | Verified | BVA | true | true | Pass |
| TDD20 | 750 | 500.01 | Verified | BVA | true | true | Pass |
| TDD21 | 750 | 200 | Closed | Decision Table | false | false | Pass |
| TDD22 | 750 | 700 | Closed | Decision Table | false | false | Pass |
| TDD23 | 750 | 200 | Suspended | Decision Table | false | false | Pass |
| TDD24 | 750 | 700 | Suspended | Decision Table | false | false | Pass |
| TDD25 | 299 | 700 | Closed | Guard Priority | false | false | Pass |
| TDD26 | 851 | 700 | Suspended | Guard Priority | false | false | Pass |
| TDD27 | 299 | 200 | Verified | Combined Conditions | Exception | Exception | Pass |
| TDD28 | 851 | 200 | Verified | Combined Conditions | Exception | Exception | Pass |

## Expected Exception

Type: IllegalArgumentException

Message: Invalid credit score. Score must be between 300 and 850.

## Expected Rejection Message

Transaction denied: Credit score below 600 threshold for high-value requests.

## Design Assumptions

- Transaction amounts are valid positive amounts.
- Other banking components enforce balance and transfer limits.
- Unverified account handling will be confirmed with the team.
- Rejection message handling will be tested during integration.

## Final Test Results

| Metric | Result |
|---|---:|
| Total unit tests | 28 |
| Passed | 28 |
| Failed | 0 |
| Pass rate | 100% |

All six exception test cases produced the expected
IllegalArgumentException type and message.