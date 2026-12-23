
# Expected Behavior – Client Credit Score Check V2

## Test Cases

| ID | Credit Score | Amount ($) | Account Status | Technique | Expected | Actual | Pass/Fail |
|---|---:|---:|---|---|---|---|---|
| TDD01 | 200 | 700 | Verified | EP | Exception | Pending | Pending |
| TDD02 | 299 | 700 | Verified | BVA | Exception | Pending | Pending |
| TDD03 | 300 | 700 | Verified | BVA | false | Pending | Pending |
| TDD04 | 301 | 700 | Verified | BVA | false | Pending | Pending |
| TDD05 | 599 | 700 | Verified | BVA | false | Pending | Pending |
| TDD06 | 600 | 700 | Verified | BVA | true | Pending | Pending |
| TDD07 | 601 | 700 | Verified | BVA | true | Pending | Pending |
| TDD08 | 849 | 700 | Verified | BVA | true | Pending | Pending |
| TDD09 | 850 | 700 | Verified | BVA | true | Pending | Pending |
| TDD10 | 851 | 700 | Verified | BVA | Exception | Pending | Pending |
| TDD11 | 900 | 700 | Verified | EP | Exception | Pending | Pending |
| TDD12 | 400 | 200 | Verified | EP | true | Pending | Pending |
| TDD13 | 400 | 700 | Verified | EP | false | Pending | Pending |
| TDD14 | 750 | 700 | Verified | EP | true | Pending | Pending |
| TDD15 | 400 | 499.99 | Verified | BVA | true | Pending | Pending |
| TDD16 | 400 | 500.00 | Verified | BVA | true | Pending | Pending |
| TDD17 | 400 | 500.01 | Verified | BVA | false | Pending | Pending |
| TDD18 | 750 | 499.99 | Verified | BVA | true | Pending | Pending |
| TDD19 | 750 | 500.00 | Verified | BVA | true | Pending | Pending |
| TDD20 | 750 | 500.01 | Verified | BVA | true | Pending | Pending |
| TDD21 | 750 | 200 | Closed | Decision Table | false | Pending | Pending |
| TDD22 | 750 | 700 | Closed | Decision Table | false | Pending | Pending |
| TDD23 | 750 | 200 | Suspended | Decision Table | false | Pending | Pending |
| TDD24 | 750 | 700 | Suspended | Decision Table | false | Pending | Pending |
| TDD25 | 299 | 700 | Closed | Guard Priority | false | Pending | Pending |
| TDD26 | 851 | 700 | Suspended | Guard Priority | false | Pending | Pending |
| TDD27 | 299 | 200 | Verified | Decision Table | Exception | Pending | Pending |
| TDD28 | 851 | 200 | Verified | Decision Table | Exception | Pending | Pending |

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
