
package com.ecommerce.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartContainer = By.className("cart-container");
    private By cartItems = By.className("cart-item");
    private By productNames = By.className("product-name");
    private By cartTotal = By.className("cart-total");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        driver.get("http://localhost:5173/myCart");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            cartContainer
        ));
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isProductInCart(String productName) {

        List<WebElement> names = driver.findElements(productNames);

        return names.stream().anyMatch(item ->
            item.getText().trim().equalsIgnoreCase(productName)
        );
    }

    public String getFirstProductName() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productNames)
        ).getText().trim();
    }

    public int getQuantity(String productName) {
        WebElement item = findCartItem(productName);

        return Integer.parseInt(
            item.findElement(By.className("item-quantity"))
                .getText().trim()
        );
    }

    public void increaseQuantity(String productName) {

        WebElement item = findCartItem(productName);

        item.findElement(By.className("plus")).click();
    }

    public void decreaseQuantity(String productName) {

        WebElement item = findCartItem(productName);

        item.findElement(By.className("minus")).click();
    }

    public void removeProduct(String productName) {

        WebElement item = findCartItem(productName);

        item.findElement(By.className("removeBtn")).click();

        wait.until(driver ->
            !isProductInCart(productName)
        );
    }

    public String getCartTotal() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartTotal)
        ).getText().trim();
    }

    private WebElement findCartItem(String productName) {

        List<WebElement> items = driver.findElements(cartItems);

        for (WebElement item : items) {

            String name = item.findElement(
                By.className("product-name")
            ).getText().trim();

            if (name.equalsIgnoreCase(productName)) {
                return item;
            }
        }

        throw new RuntimeException(
            "Product not found in cart: " + productName
        );
    }
}
