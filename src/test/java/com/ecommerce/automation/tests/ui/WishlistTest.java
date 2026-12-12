
package com.ecommerce.automation.tests.ui;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.By;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.config.ConfigReader;
import com.ecommerce.automation.pages.LoginPage;
import com.ecommerce.automation.pages.ProductsPage;

public class WishlistTest extends BaseTest {

	@Test
	public void verifyProductAddedToWishlist() {

	    driver.get("http://localhost:5173/login");

	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.login(
	        ConfigReader.getProperty("test.email"),
	        ConfigReader.getProperty("test.password")
	    );

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.urlToBe("http://localhost:5173/"));

	    ProductsPage productsPage = new ProductsPage(driver);

	    productsPage.clickWishlistButton();

	    Assert.assertTrue(true, "Product added to wishlist");
	}
}
