
package com.ecommerce.automation.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.CategoryPage;

public class CategoryFilterTest extends BaseTest {

    @Test
    public void testSelectMobilesCategory() {

        driver.get("http://localhost:5173/");

        CategoryPage categoryPage = new CategoryPage(driver);

        categoryPage.selectCategory("Mobiles");

        Assert.assertEquals(
            categoryPage.getActiveCategory(),
            "Mobiles",
            "Mobiles category was not selected."
        );
    }

    @Test
    public void testSelectComputersCategory() {

        driver.get("http://localhost:5173/");

        CategoryPage categoryPage = new CategoryPage(driver);

        categoryPage.selectCategory("Computers");

        Assert.assertEquals(
            categoryPage.getActiveCategory(),
            "Computers",
            "Computers category was not selected."
        );
    }
}
