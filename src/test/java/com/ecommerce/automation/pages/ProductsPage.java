
package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By productCards =
            By.className("product-card");

    private By productNames =
            By.cssSelector(".product-details h3");

    private By productPrices =
            By.cssSelector(".product-details p:nth-of-type(1)");

    private By wishlistButton =
            By.cssSelector(".wishlist-icon");

    private By wishlistSuccessMessage =
            By.cssSelector(".Toastify__toast--success");
    
    private By availableWishlistButton =
    	    By.cssSelector(".wishlist-icon:not(:disabled)");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickWishlistButton() {
        WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(availableWishlistButton)
        );

        button.click();

        wait.until(driver ->
            button.getText().trim().equalsIgnoreCase("wishlisted")
        );
    }

    public String getWishlistButtonText() {
        return wait.until(
            ExpectedConditions.textToBePresentInElementLocated(
                wishlistButton, "wishlisted"
            )
        ) ? driver.findElement(wishlistButton).getText() : "";
    }

    public String getWishlistSuccessMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                wishlistSuccessMessage
            )
        ).getText();
    }

    public void clickFirstProduct() {
        wait.until(
            ExpectedConditions.elementToBeClickable(productCards)
        );
        driver.findElements(productCards).get(0).click();
    }

    public int getProductCount() {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productCards)
        );
        return driver.findElements(productCards).size();
    }

    public List<WebElement> getProductNames() {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productNames)
        );
        return driver.findElements(productNames);
    }

    public List<WebElement> getProductPrices() {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productPrices)
        );
        return driver.findElements(productPrices);
    }
}
