# Page 1: Login. Test data comes from login_data.csv.
# First run BankWebServer in IntelliJ, then:  pytest -v test_login.py
import base64
import csv
import os

import pytest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

with open("login_data.csv", newline="") as file:
    test_data = list(csv.DictReader(file))


def save_picture(driver, name):
    # Saves a picture of the whole page (not only the visible part) in "screenshots"
    os.makedirs("screenshots", exist_ok=True)
    picture = driver.execute_cdp_cmd("Page.captureScreenshot", {"captureBeyondViewport": True})
    with open("screenshots/" + name + ".png", "wb") as file:
        file.write(base64.b64decode(picture["data"]))


@pytest.mark.parametrize("test", test_data)
def test_login(test):
    driver = webdriver.Chrome()
    try:
        driver.get("http://localhost:8090/login.html")
        driver.find_element(By.ID, "clientId").send_keys(test["ClientID"])
        driver.find_element(By.ID, "password").send_keys(test["Password"])
        if test["Role"] == "Client":
            driver.find_element(By.ID, "roleClient").click()
        if test["Role"] == "Administrator":
            driver.find_element(By.ID, "roleAdmin").click()
        driver.find_element(By.CSS_SELECTOR, "button[type='submit']").click()

        message = WebDriverWait(driver, 10).until(
            EC.visibility_of_element_located((By.ID, test["ElementID"]))
        )
        if "Dashboard" in test["Expected"]:
            # Wait until the accounts are loaded, so the picture is not empty
            WebDriverWait(driver, 10).until(
                EC.visibility_of_element_located((By.CLASS_NAME, "green"))
            )
        save_picture(driver, "login_" + test["TestID"])
        print(test["TestID"], "Expected:", test["Expected"], "| Actual:", message.text)
        assert message.text == test["Expected"]
    finally:
        driver.quit()


def test_logout():
    driver = webdriver.Chrome()
    try:
        driver.get("http://localhost:8090/login.html")
        driver.find_element(By.ID, "clientId").send_keys("ACC-1001")
        driver.find_element(By.ID, "password").send_keys("pass1001")
        driver.find_element(By.ID, "roleClient").click()
        driver.find_element(By.ID, "loginButton").click()
        WebDriverWait(driver, 10).until(
            EC.visibility_of_element_located((By.ID, "dashboardHeading"))
        )

        driver.find_element(By.ID, "logoutButton").click()
        heading = WebDriverWait(driver, 10).until(
            EC.visibility_of_element_located((By.ID, "loginHeading"))
        )
        save_picture(driver, "login_L15_logout")
        assert heading.text == "Bank Login"
    finally:
        driver.quit()
