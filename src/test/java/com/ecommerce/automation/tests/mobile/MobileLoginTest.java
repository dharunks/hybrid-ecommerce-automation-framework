
package com.ecommerce.automation.tests.mobile;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.mobile.MobileDriverManager;

public class MobileLoginTest {

    @Test
    public void verifyMobileLogin() throws Exception {

        WebDriver driver = null;

        try {
            // 1. Load credentials from config.properties
            Properties properties = new Properties();

            try (InputStream input = getClass()
                    .getClassLoader()
                    .getResourceAsStream("config.properties")) {

                Assert.assertNotNull(input,
                        "config.properties was not found!");

                properties.load(input);
            }

            String email = properties.getProperty("test.email");
            String password = properties.getProperty("test.password");

            Assert.assertNotNull(email, "test.email is missing!");
            Assert.assertNotNull(password, "test.password is missing!");

            // 2. Start Appium driver
            MobileDriverManager.startDriver();
            driver = MobileDriverManager.getDriver();

            // 3. Open login page
            driver.get("http://10.0.2.2:5173/login");

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(20));

            // 4. Enter email
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("email"))).sendKeys(email);

            // 5. Enter password
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("password"))).sendKeys(password);

            // 6. Click Login
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".login-submit-btn"))).click();

            // 7. Wait for navigation away from login page
            wait.until(ExpectedConditions.not(
                    ExpectedConditions.urlContains("/login")));

            // 8. Verify login
            Assert.assertFalse(
                    driver.getCurrentUrl().contains("/login"),
                    "Login failed! Still on the login page.");

            System.out.println("Login successful!");
            System.out.println("Current URL: " + driver.getCurrentUrl());

        } finally {

            // 9. Close Appium session
            if (driver != null) {
                MobileDriverManager.quitDriver();
            }
        }
    }
}
