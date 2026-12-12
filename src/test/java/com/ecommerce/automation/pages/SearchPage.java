
package com.ecommerce.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchBox = By.cssSelector("input.search-box");
    private final By productNames = By.cssSelector(".product-details h3");
    private final By productCards = By.className("product-card");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchProduct(String productName) {
        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();
        search.sendKeys(productName);
        search.sendKeys(Keys.ENTER);
    }

    public int getProductCount() {
        List<WebElement> products = driver.findElements(productCards);

        int visibleCount = 0;

        for (WebElement product : products) {
            if (product.isDisplayed()) {
                visibleCount++;
            }
        }

        return visibleCount;
    }

    public boolean isProductDisplayed(String productName) {
        return wait.until(d -> {
            try {
                List<WebElement> products = d.findElements(productNames);

                return products.stream().anyMatch(product ->
                        product.getText().trim()
                                .equalsIgnoreCase(productName));
            } catch (StaleElementReferenceException e) {
                return false;
            }
        });
    }
}
