
package com.ecommerce.automation.pages.mobile;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class MobileHomePage {

    private WebDriver driver;

    private String websiteURL = "http://10.0.2.2:5173/";

    private By pageBody = By.tagName("body");
    private By productCards = By.cssSelector(".product-card");
    private By productNames = By.cssSelector(".product-card h3");
    
    private By searchBox = By.cssSelector(".search-box");
    private By suggestions = By.cssSelector(".suggestion-item");
    
    private By firstProductCard = By.cssSelector(".product-card");

    public MobileHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openWebsite() {
        driver.get(websiteURL);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isPageLoaded() {
        return driver.findElement(pageBody).isDisplayed();
    }

    public List<String> getProductNames() {
        return driver.findElements(productNames)
                .stream()
                .map(element -> element.getText())
                .collect(Collectors.toList());
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }
    

	public void searchProduct(String productName) {
	
	    WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(15));
	
	    WebElement search = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(searchBox)
	    );
	
	    search.clear();
	    search.sendKeys(productName);
	
	    WebElement suggestion = wait.until(
	            ExpectedConditions.elementToBeClickable(suggestions)
	    );
	
	    suggestion.click();
	
	    // Wait until the search results contain exactly one product.
	    wait.until(driver ->
	            driver.findElements(productCards).size() == 1
	    );
	}


    public boolean isProductDisplayed(String productName) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(productCards)
        );

        for (String name : getProductNames()) {
            if (name.equalsIgnoreCase(productName)) {
                return true;
            }
        }

        return false;
    }
    
    public void clickFirstProduct() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement product = wait.until(
                ExpectedConditions.elementToBeClickable(firstProductCard)
        );

        product.click();
    }
    
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }
}
