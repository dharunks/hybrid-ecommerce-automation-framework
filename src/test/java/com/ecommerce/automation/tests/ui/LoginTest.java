
package com.ecommerce.automation.tests.ui;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.config.ConfigReader;
import com.ecommerce.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifySuccessfulLogin() {

        driver.get("http://localhost:5173/login");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
            ConfigReader.getProperty("test.email"),
            ConfigReader.getProperty("test.password")
        );

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        boolean redirected = wait.until(
            ExpectedConditions.urlToBe("http://localhost:5173/")
        );

        Assert.assertTrue(
            redirected,
            "Login did not redirect to home page"
        );
    }
}
