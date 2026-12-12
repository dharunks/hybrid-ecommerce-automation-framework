
package com.ecommerce.automation.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

    @Test
    public void testRegistrationWithExistingEmail() {

        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        registrationPage.openRegistrationPage();

        registrationPage.register(
                "AutomationTest",
                "dharunks020@gmail.com",
                "Test@12345"
        );

        // Wait briefly for the application response.
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        boolean otpPageDisplayed =
                driver.getPageSource().contains("OTP Verification");

        Assert.assertFalse(
                otpPageDisplayed,
                "Registration should not proceed with an existing email."
        );
    }
}
