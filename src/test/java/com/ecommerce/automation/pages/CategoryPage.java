
package com.ecommerce.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CategoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By categories = By.cssSelector(".category");
    private By activeCategory =
            By.cssSelector(".category.active");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectCategory(String categoryName) {
        By category = By.xpath(
            "//p[contains(@class,'category') and normalize-space()='" 
            + categoryName + "']"
        );

        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(category)
        );

        element.click();

        wait.until(ExpectedConditions.attributeContains(
            category, "class", "active"
        ));
    }

    public String getActiveCategory() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(activeCategory)
        ).getText().trim();
    }
}
