
package com.ecommerce.automation.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;


import com.ecommerce.automation.mobile.MobileDriverManager;
import com.ecommerce.automation.pages.mobile.MobileHomePage;
import com.ecommerce.automation.pages.mobile.MobileProductDetailsPage;

public class MobileProductDetailsVerificationTest {

    @Test
    public void verifyProductDetails() {

        try {
            MobileDriverManager.startDriver();

            MobileHomePage homePage =
                    new MobileHomePage(MobileDriverManager.getDriver());

            homePage.openWebsite();

            String expectedProduct = "Acer Swift X 14";

            homePage.searchProduct(expectedProduct);
            homePage.clickFirstProduct();
            
            System.out.println("Current URL: " +
                    MobileDriverManager.getDriver().getCurrentUrl());

            System.out.println("Page Source: " +
                    MobileDriverManager.getDriver().getPageSource());

            MobileProductDetailsPage detailsPage =
                    new MobileProductDetailsPage(
                            MobileDriverManager.getDriver()
                    );

            Assert.assertEquals(
                    detailsPage.getProductName(),
                    expectedProduct
            );

            Assert.assertTrue(
                    detailsPage.getProductDescription().length() > 0
            );

            Assert.assertEquals(
                    detailsPage.getProductPrice(),
                    "₹84999"
            );

            Assert.assertTrue(detailsPage.isProductImageDisplayed());
            Assert.assertTrue(detailsPage.isAddToCartDisplayed());
            Assert.assertTrue(detailsPage.isOrderNowDisplayed());

            System.out.println("Product Name: "
                    + detailsPage.getProductName());

            System.out.println("Product Price: "
                    + detailsPage.getProductPrice());

            System.out.println("Product Description: "
                    + detailsPage.getProductDescription());

            System.out.println("Product Image: Displayed");
            System.out.println("Add to Cart: Available");
            System.out.println("Order Now: Available");

            System.out.println("Product details verification passed!");

        } finally {
            MobileDriverManager.quitDriver();
        }
    }
}
