
package com.ecommerce.automation.pages.mobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileCartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartItems = By.cssSelector(".cart-item");

    public MobileCartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openCart() {
        driver.get("http://10.0.2.2:5173/myCart");
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public String getCartPageSource() {
        wait.until(ExpectedConditions.urlContains("/myCart"));
        return driver.getPageSource();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }
}
