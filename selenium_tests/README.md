# UI Tests 

## How to run
1. Run `src/main/java/banking/BankWebServer.java` in IntelliJ and keep it running.
   The GUI opens at http://localhost:8090/login.html
2. Open a second terminal in the `selenium_tests` folder:
   cd selenium_tests
3. Install the tools (only once):
   pip install selenium pytest
4. Run one file at a time:
   python -m pytest -v test_login.py
   python -m pytest -v test_dashboard.py
   python -m pytest -v test_admin.py
   python -m pytest -v test_defects.py
   
   
## Test accounts

| ID | Password | Role | Status | Balance | Credit score |
|---|---|---|---|---|---|
| ACC-1001 | pass1001 | Client | Verified | 5000 | 750 |
| ACC-1002 | pass1002 | Client | Verified | 2000 | 500 |
| ACC-1003 | pass1003 | Client | Suspended | 3000 | 700 |
| ACC-1004 | pass1004 | Client | Closed | 1000 | 700 |
| ACC-1005 | pass1005 | Client | Unverified | 1500 | 700 |
| ACC-1006 | pass1006 | Client | Verified | 4000 | 299 (invalid) |
| ACC-9999 | admin123 | Administrator | | | |

