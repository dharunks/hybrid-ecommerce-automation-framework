
package com.ecommerce.automation.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.ecommerce.automation.base.DriverFactory;
import com.ecommerce.automation.config.ConfigReader;
import com.ecommerce.automation.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        driver = DriverFactory.getDriver();

        String baseUrl = ConfigReader.getProperty("frontend.url");
        baseUrl = baseUrl.replaceAll("/+$", "");

        driver.get(baseUrl + "/login");
        
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page title: " + driver.getTitle());

        loginPage = new LoginPage(driver);
    }
    
    @When("the user enters valid email and password")
    public void theUserEntersValidCredentials() {

        loginPage.enterEmail(
            ConfigReader.getProperty("test.email")
        );

        loginPage.enterPassword(
            ConfigReader.getProperty("test.password")
        );
    }

    @When("the user clicks the login button")
    public void theUserClicksLoginButton() {

        loginPage.clickLogin();
    }

    @Then("the user should be redirected to the home page")
    public void theUserShouldBeRedirectedToHomePage() {

        // Wait briefly for navigation after login
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> !d.getCurrentUrl().endsWith("/login"));

        System.out.println("URL after login: " + driver.getCurrentUrl());

        Assert.assertTrue(
                driver.getCurrentUrl().endsWith("/"),
                "Login did not redirect to the home page"
        );
    }
}
