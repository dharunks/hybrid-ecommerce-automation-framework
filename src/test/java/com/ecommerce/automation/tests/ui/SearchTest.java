
package com.ecommerce.automation.tests.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.SearchPage;

public class SearchTest extends BaseTest {

    @Test
    public void testSearchExistingProduct() {

        driver.get("http://localhost:5173/");

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchProduct("Adidas Ultraboost 23");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("product-card")
        ));

        Assert.assertTrue(
                searchPage.isProductDisplayed("Adidas Ultraboost 23"),
                "Expected product was not displayed."
        );
    }

    @Test
    public void testSearchNonExistingProduct() {

        driver.get("http://localhost:5173/");

        SearchPage searchPage = new SearchPage(driver);

        searchPage.searchProduct("XYZNonExistingProduct123");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        By productCards = By.className("product-card");

        // Wait until the search results contain no product cards.
        wait.until(d -> d.findElements(productCards).isEmpty());

        // Fetch the elements again after the page update.
        int productCount = driver.findElements(productCards).size();

        Assert.assertEquals(
                productCount,
                0,
                "Products were displayed for an invalid search."
        );

        System.out.println(
                "Search validation passed: No products displayed."
        );
    }
}
