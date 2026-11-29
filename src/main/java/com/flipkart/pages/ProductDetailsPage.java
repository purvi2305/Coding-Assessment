package com.flipkart.pages;

import com.flipkart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class ProductDetailsPage extends BasePage {

    // Candidate selector supplied from the inspected Flipkart product page.
    // Re-check this selector if Flipkart changes its DOM.
    private By productTitle = By.cssSelector(
            "h1.v1zwn21n.v1zwn27._1psv1zeb9._1psv1ze0"
    );

    private By addToCart = By.xpath(
            "//*[normalize-space(text())='Buy with EMI']/ancestor::div[contains(@class,'grid-formation')][1]/parent::div/preceding-sibling::div[1]//div[1]"
    );

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    // Switches focus to the new product tab opened from search results.
    public void switchToProductTab(String parentWindow) {
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> windowHandles = driver.getWindowHandles();

        for (String windowHandle : windowHandles) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                wait.until(ExpectedConditions.urlContains("/p/"));
                return;
            }
        }

        throw new RuntimeException("Product tab was not opened.");
    }

    // Verifies the visible product title, not merely a product-like URL.
    public boolean isProductDetailsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));

            String actualProductName = getProductName();

            return actualProductName.equals("Apple iPhone 17 (Black, 256 GB)");

        } catch (Exception e) {
            return false;
        }
    }

    // Retrieves the actual product title text from the page.
    public String getProductName() {
        try {
            if (isPresent(productTitle)) {
                return normalize(getText(productTitle));
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isAddToCartAvailable() {
        try {
            WebElement button = firstVisible(addToCart);
            return button.isDisplayed() && button.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        firstVisible(addToCart).click();
    }
}
