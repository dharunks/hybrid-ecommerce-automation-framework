
package com.ecommerce.automation.tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.mobile.MobileDriverManager;
import com.ecommerce.automation.pages.mobile.MobileHomePage;

public class MobileHomePageTest {

    @Test
    public void verifyMobileWebsite() {

        try {
            MobileDriverManager.startDriver();

            MobileHomePage homePage =
                    new MobileHomePage(MobileDriverManager.getDriver());

            homePage.openWebsite();

            Assert.assertTrue(
                    homePage.isPageLoaded(),
                    "Website did not load!"
            );

            System.out.println("Website opened successfully!");
            System.out.println("Page Title: " + homePage.getPageTitle());

            int count = homePage.getProductCount();

            System.out.println("Total Products: " + count);

            Assert.assertTrue(
                    count > 0,
                    "No products displayed on mobile!"
            );

            System.out.println("Product Names:");

            for (String name : homePage.getProductNames()) {
                System.out.println(name);
            }

        } finally {
            MobileDriverManager.quitDriver();
        }
    }
}
