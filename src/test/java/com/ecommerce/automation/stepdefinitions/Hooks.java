
package com.ecommerce.automation.stepdefinitions;

import com.ecommerce.automation.base.DriverFactory;
import com.ecommerce.automation.utils.ExtentReportManager;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.util.Base64;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {

        ExtentReportManager.createTest(scenario.getName());

        ExtentReportManager.getTest()
                .log(Status.INFO, "Scenario execution started");

        // Launch browser only for UI scenarios
        if (scenario.getSourceTagNames().contains("@ui")) {

            DriverFactory.getDriver();
            System.out.println("UI Scenario: Browser launched successfully");

        } else {

            System.out.println("API Scenario: Browser not required");

        }
    }

    @After
    public void tearDown(Scenario scenario) {

        boolean isUiScenario =
                scenario.getSourceTagNames().contains("@ui");

        if (scenario.isFailed()) {

            if (isUiScenario && DriverFactory.getDriver() != null) {

                byte[] screenshot = ((TakesScreenshot)
                        DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);

                // Attach screenshot to Cucumber report
                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failed Scenario Screenshot"
                );

                // Convert screenshot to Base64
                String base64Screenshot =
                        Base64.getEncoder().encodeToString(screenshot);

                // Attach screenshot to Extent Report
                ExtentReportManager.getTest().fail(
                        "Scenario failed",
                        MediaEntityBuilder
                                .createScreenCaptureFromBase64String(
                                        base64Screenshot,
                                        "Failure Screenshot"
                                )
                                .build()
                );

                System.out.println("Failure screenshot captured");

            } else {

                ExtentReportManager.getTest()
                        .log(Status.FAIL, "Scenario failed");

            }

        } else {

            ExtentReportManager.getTest()
                    .log(Status.PASS, "Scenario passed");

        }

        // Save Extent Report
        ExtentReportManager.getInstance().flush();

        ExtentReportManager.removeTest();

        // Close browser only for UI scenarios
        if (isUiScenario) {

            DriverFactory.quitDriver();
            System.out.println("Browser closed successfully");

        }
    }
}
