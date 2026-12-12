
package com.ecommerce.automation.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.mobile.MobileDriverManager;
import com.ecommerce.automation.pages.mobile.MobileHomePage;

public class MobileProductSearchTest {

    @Test
    public void verifyMobileProductSearch() {

        try {
            MobileDriverManager.startDriver();

            MobileHomePage homePage =
                    new MobileHomePage(MobileDriverManager.getDriver());

            homePage.openWebsite();

            String productName = "Acer Swift X 14";

            homePage.searchProduct(productName);

            int count = homePage.getProductCount();

            System.out.println("Search Product: " + productName);
            System.out.println("Displayed Product Count: " + count);

            Assert.assertEquals(
                    count,
                    1,
                    "Search should display exactly one product!"
            );

            Assert.assertTrue(
                    homePage.isProductDisplayed(productName),
                    "Expected product was not displayed!"
            );

            System.out.println("Product search test passed!");

        } finally {
            MobileDriverManager.quitDriver();
        }
    }
}
