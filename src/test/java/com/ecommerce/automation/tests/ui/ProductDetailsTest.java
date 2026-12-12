
package com.ecommerce.automation.tests.ui;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.ProductsPage;

public class ProductDetailsTest extends BaseTest {

    @Test
    public void verifyProductNavigation() {

        String homePageUrl = driver.getCurrentUrl();

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.clickFirstProduct();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
            d -> !d.getCurrentUrl().equals(homePageUrl)
        );

        Assert.assertNotEquals(
            driver.getCurrentUrl(),
            homePageUrl,
            "Product navigation did not happen"
        );
    }
}
