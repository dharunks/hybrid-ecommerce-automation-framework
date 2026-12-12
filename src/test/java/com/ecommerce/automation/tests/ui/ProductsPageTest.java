
package com.ecommerce.automation.tests.ui;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.automation.base.BaseTest;
import com.ecommerce.automation.pages.ProductsPage;

public class ProductsPageTest extends BaseTest {

    @Test
    public void verifyProductsAreDisplayed() {

        ProductsPage productsPage = new ProductsPage(driver);

        int productCount = productsPage.getProductCount();

        Assert.assertTrue(
            productCount > 0,
            "No products are displayed"
        );
    }

    @Test
    public void verifyProductNamesAreDisplayed() {

        ProductsPage productsPage = new ProductsPage(driver);

        for (WebElement product : productsPage.getProductNames()) {

            Assert.assertFalse(
                product.getText().trim().isEmpty(),
                "Product name is empty"
            );
        }
    }

    @Test
    public void verifyProductPricesAreDisplayed() {

        ProductsPage productsPage = new ProductsPage(driver);

        for (WebElement price : productsPage.getProductPrices()) {

            Assert.assertFalse(
                price.getText().trim().isEmpty(),
                "Product price is empty"
            );
        }
    }
}
