
package com.ecommerce.automation.tests.ui;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.CartPage;
import com.ecommerce.automation.pages.LoginPage;
import com.ecommerce.automation.config.ConfigReader;

public class CartTest extends BaseTest {

    private void loginUser() {

    	driver.get("http://localhost:5173/login");

    	LoginPage loginPage = new LoginPage(driver);

    	loginPage.login(
    	    ConfigReader.getProperty("test.email"),
    	    ConfigReader.getProperty("test.password")
    	);

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.urlToBe(
            "http://localhost:5173/"
        ));
    }

    @Test
    public void testCartDisplaysProducts() {

        loginUser();

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();

        Assert.assertTrue(
            cartPage.getCartItemCount() > 0,
            "Cart should contain at least one product."
        );

        System.out.println(
            "Cart item count: " + cartPage.getCartItemCount()
        );
    }

    @Test
    public void testIncreaseProductQuantity() {

        loginUser();

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();

        Assert.assertTrue(
            cartPage.getCartItemCount() > 0,
            "Cart is empty. Cannot test quantity."
        );

        String productName = cartPage.getFirstProductName();

        int initialQuantity = cartPage.getQuantity(productName);

        cartPage.increaseQuantity(productName);

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(d ->
            cartPage.getQuantity(productName) == initialQuantity + 1
        );

        int updatedQuantity = cartPage.getQuantity(productName);

        Assert.assertEquals(
            updatedQuantity,
            initialQuantity + 1,
            "Product quantity was not increased."
        );
    }

    @Test
    public void testCartTotalIsDisplayed() {

        loginUser();

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();

        Assert.assertTrue(
            cartPage.getCartTotal().contains("Total"),
            "Cart total is not displayed."
        );

        System.out.println(
            "Cart total: " + cartPage.getCartTotal()
        );
    }
}
