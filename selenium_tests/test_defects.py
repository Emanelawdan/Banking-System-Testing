# Defect tests: each one is EXPECTED TO FAIL, because it shows a real bug in the banking code.
# The expected results come from the project guidelines and the team's test design.
# First run BankWebServer in IntelliJ, then:  python -m pytest -v test_defects.py
import base64
import os
import pytest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC


def save_picture(driver, name):
    # Saves a picture of the whole page (not only the visible part) in "screenshots"
    os.makedirs("screenshots", exist_ok=True)
    picture = driver.execute_cdp_cmd("Page.captureScreenshot", {"captureBeyondViewport": True})
    with open("screenshots/" + name + ".png", "wb") as file:
        file.write(base64.b64decode(picture["data"]))


def wait_for(driver, locator):
    return WebDriverWait(driver, 10).until(EC.visibility_of_element_located(locator))


def login_client(driver):
    # Logs in as ACC-1001: Verified, balance 5000, credit score 750
    driver.get("http://localhost:8090/login.html")
    driver.find_element(By.ID, "resetButton").click()
    wait_for(driver, (By.ID, "resetMessage"))
    driver.find_element(By.ID, "clientId").send_keys("ACC-1001")
    driver.find_element(By.ID, "password").send_keys("pass1001")
    driver.find_element(By.ID, "roleClient").click()
    driver.find_element(By.ID, "loginButton").click()
    wait_for(driver, (By.CSS_SELECTOR, "#accountStatus.green"))


def do_transaction(driver, button, amount, target):
    # Opens the page again so the fields are empty, does one transaction, returns the message
    driver.get("http://localhost:8090/dashboard.html")
    wait_for(driver, (By.CSS_SELECTOR, "#accountStatus.green"))
    driver.find_element(By.ID, "amount").send_keys(amount)
    driver.find_element(By.ID, "targetAccount").send_keys(target)
    driver.find_element(By.ID, button).click()
    return wait_for(driver, (By.ID, "notification")).text


# BUG 1: the guidelines allow at most $1,000 of transfers per day, but only each transfer is checked
def test_bug1_daily_transfer_limit():
    driver = webdriver.Chrome()
    try:
        login_client(driver)
        first = do_transaction(driver, "transferButton", "1000", "ACC-1002")
        assert first == "Transfer successful"

        second = do_transaction(driver, "transferButton", "1000", "ACC-1002")
        save_picture(driver, "bug1_daily_transfer_limit")
        assert "Transfer failed" in second
    finally:
        driver.quit()





# BUG 2: withdrawing the whole balance must work, but it fails after using cents
def test_bug2_withdraw_whole_balance_with_cents():
    driver = webdriver.Chrome()
    try:
        login_client(driver)
        do_transaction(driver, "withdrawButton", "0.10", "")
        do_transaction(driver, "withdrawButton", "0.10", "")
        assert driver.find_element(By.ID, "balance").text == "4999.80"

        message = do_transaction(driver, "withdrawButton", "4999.80", "")
        save_picture(driver, "bug2_whole_balance_with_cents")
        assert message == "Withdrawal successful"
    finally:
        driver.quit()


# BUGS 3 to 7: money still moves for Unverified and Suspended accounts
# Guidelines, section 3: Unverified = no deposits or withdrawals, Suspended = view-only
@pytest.mark.parametrize("bug, client_id, password, colour, button, target, expected", [
    ("bug3", "ACC-1005", "pass1005", "gray", "depositButton", "", "Deposit failed"),
    ("bug4", "ACC-1005", "pass1005", "gray", "withdrawButton", "", "Withdrawal failed"),
    ("bug5", "ACC-1003", "pass1003", "orange", "depositButton", "", "Deposit failed"),
    ("bug6", "ACC-1001", "pass1001", "green", "transferButton", "ACC-1005", "Transfer failed"),
    ("bug7", "ACC-1001", "pass1001", "green", "transferButton", "ACC-1003", "Transfer failed"),
])
def test_account_state_bugs(bug, client_id, password, colour, button, target, expected):
    driver = webdriver.Chrome()
    try:
        driver.get("http://localhost:8090/login.html")
        driver.find_element(By.ID, "resetButton").click()
        wait_for(driver, (By.ID, "resetMessage"))
        driver.find_element(By.ID, "clientId").send_keys(client_id)
        driver.find_element(By.ID, "password").send_keys(password)
        driver.find_element(By.ID, "roleClient").click()
        driver.find_element(By.ID, "loginButton").click()
        wait_for(driver, (By.CSS_SELECTOR, "#accountStatus." + colour))

        driver.find_element(By.ID, "amount").send_keys("50")
        driver.find_element(By.ID, "targetAccount").send_keys(target)
        driver.find_element(By.ID, button).click()
        message = wait_for(driver, (By.ID, "notification"))
        save_picture(driver, bug)
        assert expected in message.text
    finally:
        driver.quit()