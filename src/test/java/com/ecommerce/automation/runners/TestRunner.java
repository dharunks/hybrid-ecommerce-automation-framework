
package com.ecommerce.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.ecommerce.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/login-report.html"
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
