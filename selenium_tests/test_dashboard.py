# Page 2: Client Dashboard.
# First run BankWebServer in IntelliJ, then:  pytest -v test_dashboard.py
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


def open_dashboard(driver, client_id, password, colour):
    driver.get("http://localhost:8090/login.html")
    # Start every test from the same data, so tests do not depend on each other
    driver.find_element(By.ID, "resetButton").click()
    wait_for(driver, (By.ID, "resetMessage"))

    driver.find_element(By.ID, "clientId").send_keys(client_id)
    driver.find_element(By.ID, "password").send_keys(password)
    driver.find_element(By.ID, "roleClient").click()
    driver.find_element(By.ID, "loginButton").click()
    # The status gets its colour only after the account is loaded
    wait_for(driver, (By.CSS_SELECTOR, "#accountStatus." + colour))


# Status -> label colour. LOCKED means the three buttons are disabled.
@pytest.mark.parametrize("client_id, password, status, colour, buttons", [
    ("ACC-1001", "pass1001", "Verified", "green", "OPEN"),
    ("ACC-1003", "pass1003", "Suspended", "orange", "LOCKED"),
    ("ACC-1004", "pass1004", "Closed", "red", "LOCKED"),
    ("ACC-1005", "pass1005", "Unverified", "gray", "LOCKED"),
])
def test_status_and_buttons(client_id, password, status, colour, buttons):
    driver = webdriver.Chrome()
    try:
        open_dashboard(driver, client_id, password, colour)
        label = wait_for(driver, (By.CSS_SELECTOR, "#accountStatus." + colour))
        assert label.text == status

        save_picture(driver, "dashboard_status_" + status)
        for button in ["depositButton", "withdrawButton", "transferButton"]:
            if buttons == "LOCKED":
                wait_for(driver, (By.CSS_SELECTOR, "#" + button + "[disabled]"))
            else:
                # An enabled button reacts to a click: with no amount it shows an error
                driver.get("http://localhost:8090/dashboard.html")
                wait_for(driver, (By.CSS_SELECTOR, "#accountStatus." + colour))
                driver.find_element(By.ID, button).click()
                error = wait_for(driver, (By.ID, "amountError"))
                assert error.text == "Amount cannot be blank."
    finally:
        driver.quit()


# Wrong amounts: an inline error is shown and the balance stays the same
@pytest.mark.parametrize("button, amount, expected", [
    ("depositButton", "", "Amount cannot be blank."),
    ("depositButton", "0", "Amount must be greater than zero."),
    ("depositButton", "-1", "Amount must be greater than zero."),
    ("depositButton", "abc", "Amount must be a number with at most 2 decimals."),
    ("withdrawButton", "0", "Amount must be greater than zero."),
    ("withdrawButton", "-1", "Amount must be greater than zero."),
    ("transferButton", "0", "Amount must be greater than zero."),
    ("transferButton", "-1", "Amount must be greater than zero."),
])
def test_invalid_amount(button, amount, expected):
    driver = webdriver.Chrome()
    try:
        open_dashboard(driver, "ACC-1001", "pass1001", "green")
        driver.find_element(By.ID, "amount").send_keys(amount)
        driver.find_element(By.ID, button).click()
        error = wait_for(driver, (By.ID, "amountError"))
        save_picture(driver, "dashboard_amount_" + button + "_" + amount)
        assert error.text == expected
        assert driver.find_element(By.ID, "balance").text == "5000.00"
    finally:
        driver.quit()


# Wrong target account: an inline error is shown and the balance stays the same
@pytest.mark.parametrize("target, expected", [
    ("", "Target account cannot be blank."),
    ("12345", "Invalid format. Expected format: ACC-XXXX."),
])
def test_invalid_target(target, expected):
    driver = webdriver.Chrome()
    try:
        open_dashboard(driver, "ACC-1001", "pass1001", "green")
        driver.find_element(By.ID, "amount").send_keys("50")
        driver.find_element(By.ID, "targetAccount").send_keys(target)
        driver.find_element(By.ID, "transferButton").click()
        error = wait_for(driver, (By.ID, "targetError"))
        save_picture(driver, "dashboard_target_" + target)
        assert error.text == expected
        assert driver.find_element(By.ID, "balance").text == "5000.00"
    finally:
        driver.quit()


LOW_SCORE = "Transaction denied: Credit score below 600 threshold for high-value requests."
BAD_SCORE = "Invalid credit score. Score must be between 300 and 850."


# ACC-1001: balance 5000, score 750 | ACC-1002: balance 2000, score 500 | ACC-1006: balance 4000, score 299
@pytest.mark.parametrize("client_id, password, button, amount, target, expected, balance", [
    ("ACC-1001", "pass1001", "depositButton", "1", "", "Deposit successful", "5001.00"),
    ("ACC-1001", "pass1001", "withdrawButton", "5000", "", "Withdrawal successful", "0.00"),
    ("ACC-1001", "pass1001", "withdrawButton", "5001", "", "Withdrawal failed", "5000.00"),
    ("ACC-1001", "pass1001", "transferButton", "1000", "ACC-1002", "Transfer successful", "4000.00"),
    ("ACC-1001", "pass1001", "transferButton", "1001", "ACC-1002", "Transfer failed", "5000.00"),
    ("ACC-1001", "pass1001", "transferButton", "50", "ACC-5555", "Account not found", "5000.00"),
    ("ACC-1001", "pass1001", "transferButton", "50", "ACC-1003", "Target account is not Verified", "5000.00"),
    ("ACC-1001", "pass1001", "transferButton", "50", "ACC-1001", "Cannot transfer to the same account", "5000.00"),
    ("ACC-1002", "pass1002", "transferButton", "500", "ACC-1001", "Transfer successful", "1500.00"),
    ("ACC-1002", "pass1002", "transferButton", "501", "ACC-1001", LOW_SCORE, "2000.00"),
    ("ACC-1002", "pass1002", "withdrawButton", "501", "", LOW_SCORE, "2000.00"),
    ("ACC-1006", "pass1006", "transferButton", "600", "ACC-1001", BAD_SCORE, "4000.00"),
])
def test_transaction(client_id, password, button, amount, target, expected, balance):
    driver = webdriver.Chrome()
    try:
        open_dashboard(driver, client_id, password, "green")
        driver.find_element(By.ID, "amount").send_keys(amount)
        driver.find_element(By.ID, "targetAccount").send_keys(target)
        driver.find_element(By.ID, button).click()

        message = wait_for(driver, (By.ID, "notification"))
        save_picture(driver, "dashboard_" + client_id + "_" + button + "_" + amount + "_" + target)
        assert expected in message.text
        assert driver.find_element(By.ID, "balance").text == balance
    finally:
        driver.quit()


# A transfer above the balance: 100 is left in the account and the client tries to transfer 101
def test_transfer_above_balance():
    driver = webdriver.Chrome()
    try:
        open_dashboard(driver, "ACC-1001", "pass1001", "green")
        driver.find_element(By.ID, "amount").send_keys("4900")
        driver.find_element(By.ID, "withdrawButton").click()
        message = wait_for(driver, (By.ID, "notification"))
        assert message.text == "Withdrawal successful"

        # Open the page again so the fields are empty
        driver.get("http://localhost:8090/dashboard.html")
        wait_for(driver, (By.CSS_SELECTOR, "#accountStatus.green"))
        assert driver.find_element(By.ID, "balance").text == "100.00"

        driver.find_element(By.ID, "amount").send_keys("101")
        driver.find_element(By.ID, "targetAccount").send_keys("ACC-1002")
        driver.find_element(By.ID, "transferButton").click()
        message = wait_for(driver, (By.ID, "notification"))
        save_picture(driver, "dashboard_transfer_above_balance")
        assert "Transfer failed" in message.text
        assert driver.find_element(By.ID, "balance").text == "100.00"
    finally:
        driver.quit()
