# Page 3: Admin page. Tests the state diagram through the GUI.
# First run BankWebServer in IntelliJ, then:  pytest -v test_admin.py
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


def login(driver, user_id, password, role_id):
    driver.get("http://localhost:8090/login.html")
    driver.find_element(By.ID, "clientId").send_keys(user_id)
    driver.find_element(By.ID, "password").send_keys(password)
    driver.find_element(By.ID, role_id).click()
    driver.find_element(By.ID, "loginButton").click()


def open_admin(driver):
    driver.get("http://localhost:8090/login.html")
    # Start every test from the same data, so tests do not depend on each other
    driver.find_element(By.ID, "resetButton").click()
    wait_for(driver, (By.ID, "resetMessage"))
    login(driver, "ACC-9999", "admin123", "roleAdmin")
    wait_for(driver, (By.ID, "status-ACC-1001"))


# Every arrow of the state diagram (T1 Register has no button in the GUI)
@pytest.mark.parametrize("account, button, before, after", [
    ("ACC-1005", "verify", "Unverified", "Verified"),
    ("ACC-1005", "close", "Unverified", "Closed"),
    ("ACC-1001", "suspend", "Verified", "Suspended"),
    ("ACC-1001", "close", "Verified", "Closed"),
    ("ACC-1003", "appeal", "Suspended", "Verified"),
    ("ACC-1003", "close", "Suspended", "Closed"),
])
def test_valid_transition(account, button, before, after):
    driver = webdriver.Chrome()
    try:
        open_admin(driver)
        assert driver.find_element(By.ID, "status-" + account).text == before

        driver.find_element(By.ID, button + "-" + account).click()
        message = wait_for(driver, (By.ID, "notification"))
        save_picture(driver, "admin_valid_" + account + "_" + button)
        expected = account + " changed from " + before + " to " + after
        assert message.text == expected
        assert driver.find_element(By.ID, "status-" + account).text == after
        assert expected in driver.find_element(By.ID, "auditLog").text
    finally:
        driver.quit()


# Everything that is NOT an arrow in the state diagram: the button must be disabled
@pytest.mark.parametrize("account, button, status", [
    ("ACC-1005", "suspend", "Unverified"),
    ("ACC-1005", "appeal", "Unverified"),
    ("ACC-1001", "verify", "Verified"),
    ("ACC-1001", "appeal", "Verified"),
    ("ACC-1003", "verify", "Suspended"),
    ("ACC-1003", "suspend", "Suspended"),
    ("ACC-1004", "verify", "Closed"),
    ("ACC-1004", "suspend", "Closed"),
    ("ACC-1004", "close", "Closed"),
    ("ACC-1004", "appeal", "Closed"),
])
def test_illegal_transition(account, button, status):
    driver = webdriver.Chrome()
    try:
        open_admin(driver)
        blocked = wait_for(driver, (By.CSS_SELECTOR, "#" + button + "-" + account + "[disabled]"))
        blocked.click()  # clicking a disabled button must do nothing
        save_picture(driver, "admin_illegal_" + account + "_" + button)
        assert driver.find_element(By.ID, "status-" + account).text == status
    finally:
        driver.quit()


# Two browsers at once: the admin suspends the client, and the client's page locks itself
def test_suspend_locks_client_dashboard():
    admin = webdriver.Chrome()
    try:
        client = webdriver.Chrome()
        try:
            open_admin(admin)
            login(client, "ACC-1001", "pass1001", "roleClient")
            wait_for(client, (By.CSS_SELECTOR, "#accountStatus.green"))

            admin.find_element(By.ID, "suspend-ACC-1001").click()

            label = wait_for(client, (By.CSS_SELECTOR, "#accountStatus.orange"))
            save_picture(admin, "admin_suspend_1_admin_page")
            save_picture(client, "admin_suspend_2_client_locked")
            assert label.text == "Suspended"
           # wait_for(client, (By.CSS_SELECTOR, "#depositButton[disabled]"))
            wait_for(client, (By.CSS_SELECTOR, "#withdrawButton[disabled]"))
            wait_for(client, (By.CSS_SELECTOR, "#transferButton[disabled]"))
        finally:
            client.quit()
    finally:
        admin.quit()


# The admin's Logout button must go back to the login page
def test_admin_logout():
    driver = webdriver.Chrome()
    try:
        open_admin(driver)
        driver.find_element(By.ID, "logoutButton").click()
        heading = wait_for(driver, (By.ID, "loginHeading"))
        save_picture(driver, "admin_logout")
        assert heading.text == "Bank Login"
    finally:
        driver.quit()
