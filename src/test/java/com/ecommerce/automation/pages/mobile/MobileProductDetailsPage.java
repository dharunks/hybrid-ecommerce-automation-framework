
package com.ecommerce.automation.pages.mobile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MobileProductDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By productName =
            By.cssSelector(".details-section h1");

    private By productDescription =
            By.cssSelector(".description");

    private By productPrice =
            By.cssSelector(".price");

    private By productImage =
            By.cssSelector(".main-image-container img");

    private By addToCartButton =
            By.cssSelector(".cart-button");

    private By orderNowButton =
            By.cssSelector(".order-button");
    
    private By loginRequiredMessage =
            By.cssSelector(".Toastify__toast--error");

    // Constructor
    public MobileProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Get product name
    public String getProductName() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productName)
        ).getText();
    }

    // Get product description
    public String getProductDescription() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productDescription)
        ).getText();
    }

    // Get product price
    public String getProductPrice() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productPrice)
        ).getText();
    }

    // Verify product image
    public boolean isProductImageDisplayed() {
        return driver.findElement(productImage).isDisplayed();
    }

    // Verify Add to Cart button
    public boolean isAddToCartDisplayed() {
        return driver.findElement(addToCartButton).isDisplayed();
    }

    // Click Add to Cart button
    public void clickAddToCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();

        System.out.println("Add to Cart button clicked successfully!");
    }

    // Verify Order Now button
    public boolean isOrderNowDisplayed() {
        return driver.findElement(orderNowButton).isDisplayed();
    }
    
    public String getLoginRequiredMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(loginRequiredMessage)
        ).getText();
    }
}
