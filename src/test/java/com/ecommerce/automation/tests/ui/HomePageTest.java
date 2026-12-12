package com.ecommerce.automation.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.HomePage;

public class HomePageTest extends BaseTest {

    @Test
    public void homePageShouldLoad() {

        HomePage homePage = new HomePage(driver);

        Assert.assertFalse(
            homePage.getPageTitle().isEmpty(),
            "Home page title is empty"
        );

        Assert.assertTrue(
            homePage.getCurrentUrl().contains("localhost"),
            "Home page did not load"
        );
    }
}