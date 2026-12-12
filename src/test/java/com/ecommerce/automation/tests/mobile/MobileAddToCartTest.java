
package com.ecommerce.automation.tests.mobile;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.mobile.MobileDriverManager;
import com.ecommerce.automation.pages.mobile.MobileHomePage;
import com.ecommerce.automation.pages.mobile.MobileProductDetailsPage;
import com.ecommerce.automation.pages.mobile.MobileCartPage;

public class MobileAddToCartTest {

    // Scenario 1: Verify guest user must log in before adding to cart
    @Test
    public void verifyAddToCartRequiresLogin() {

        try {
            MobileDriverManager.startDriver();

            WebDriver driver = MobileDriverManager.getDriver();

            MobileHomePage homePage = new MobileHomePage(driver);

            homePage.openWebsite();
            homePage.searchProduct("Acer Swift X 14");
            homePage.clickFirstProduct();

            MobileProductDetailsPage productPage =
                    new MobileProductDetailsPage(driver);

            productPage.clickAddToCart();

            String currentURL = driver.getCurrentUrl();
            String message = productPage.getLoginRequiredMessage();

            Assert.assertTrue(
                    currentURL.contains("/login"),
                    "User should be redirected to login page");

            Assert.assertTrue(
                    message.contains("Please login to add the product"),
                    "Login-required message should be displayed");

            System.out.println("Guest Add to Cart test passed!");
            System.out.println("Redirect URL: " + currentURL);
            System.out.println("Notification: " + message);

        } finally {
            MobileDriverManager.quitDriver();
        }
    }

    // Scenario 2: Verify authenticated user can add a product to cart
    @Test
    public void verifyAuthenticatedAddToCart() throws Exception {

        WebDriver driver = null;

        try {
            // Load credentials
            Properties properties = new Properties();

            try (InputStream input = getClass()
                    .getClassLoader()
                    .getResourceAsStream("config.properties")) {

                Assert.assertNotNull(input,
                        "config.properties file not found!");

                properties.load(input);
            }

            String email = properties.getProperty("test.email");
            String password = properties.getProperty("test.password");

            Assert.assertNotNull(email, "test.email is missing!");
            Assert.assertNotNull(password, "test.password is missing!");

            // Start Appium
            MobileDriverManager.startDriver();
            driver = MobileDriverManager.getDriver();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(20));

            // Login
            driver.get("http://10.0.2.2:5173/login");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("email"))).sendKeys(email);

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("password"))).sendKeys(password);

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".login-submit-btn"))).click();

            wait.until(ExpectedConditions.not(
                    ExpectedConditions.urlContains("/login")));

            Assert.assertFalse(
                    driver.getCurrentUrl().contains("/login"),
                    "Login failed!");

            System.out.println("Login successful!");

            // Search product
            MobileHomePage homePage = new MobileHomePage(driver);

            homePage.openWebsite();
            homePage.searchProduct("Acer Swift X 14");

            Assert.assertTrue(
                    homePage.isProductDisplayed("Acer Swift X 14"),
                    "Product not found!");

            // Open product details
            homePage.clickFirstProduct();

            MobileProductDetailsPage productPage =
                    new MobileProductDetailsPage(driver);

            String productName = productPage.getProductName();

            System.out.println("Selected product: " + productName);

            // Add to cart
            productPage.clickAddToCart();

            System.out.println("Add to Cart clicked!");

            // Open existing cart page
            MobileCartPage cartPage = new MobileCartPage(driver);

            cartPage.openCart();

            wait.until(ExpectedConditions.urlContains("/myCart"));

            // Verify cart
            String cartSource = cartPage.getCartPageSource();

            int cartItemCount = cartPage.getCartItemCount();

            System.out.println("Cart item count: " + cartItemCount);

            Assert.assertTrue(
                    cartItemCount > 0,
                    "Cart is empty!");

            Assert.assertTrue(
                    cartSource.contains(productName),
                    "Selected product was not found in the cart!");

            System.out.println("Authenticated Add to Cart test passed!");
            System.out.println("Product found in cart: " + productName);

        } finally {
            if (driver != null) {
                MobileDriverManager.quitDriver();
            }
        }
    }
}
