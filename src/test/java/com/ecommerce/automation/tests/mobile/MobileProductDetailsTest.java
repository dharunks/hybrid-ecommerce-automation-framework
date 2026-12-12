
package com.ecommerce.automation.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.mobile.MobileDriverManager;
import com.ecommerce.automation.pages.mobile.MobileHomePage;

public class MobileProductDetailsTest {

    @Test
    public void verifyProductDetailsNavigation() {

        try {
            MobileDriverManager.startDriver();

            MobileHomePage homePage =
                    new MobileHomePage(MobileDriverManager.getDriver());

            homePage.openWebsite();

            String productName = "Acer Swift X 14";

            homePage.searchProduct(productName);

            Assert.assertEquals(
                    homePage.getProductCount(),
                    1,
                    "Expected one product in search results!"
            );

            homePage.clickFirstProduct();

            String currentURL = homePage.getCurrentURL();

            System.out.println("Selected Product: " + productName);
            System.out.println("Current URL: " + currentURL);

            Assert.assertNotEquals(
                    currentURL,
                    "http://10.0.2.2:5173/",
                    "Product details page did not open!"
            );

            System.out.println("Product details navigation passed!");

        } finally {
            MobileDriverManager.quitDriver();
        }
    }
}
