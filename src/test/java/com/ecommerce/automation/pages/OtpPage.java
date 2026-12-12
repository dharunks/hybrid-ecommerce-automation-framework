package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OtpPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public OtpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isOtpPageDisplayed() {
        return driver.getPageSource().contains("OTP Verification");
    }
}