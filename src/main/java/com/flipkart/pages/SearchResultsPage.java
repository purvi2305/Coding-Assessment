package com.flipkart.pages;
import com.flipkart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class SearchResultsPage extends BasePage {
    // Requested locator: validates the results heading, not an individual product card.
    private By resultsText = By.xpath("//span[contains(text(),'iPhone')]");
    // Separate candidate locator used to select a product from the results.
    private By productLinks = By.xpath("//a[contains(@href,'/p/')]");
    public SearchResultsPage(WebDriver driver) { super(driver); }
    public boolean hasProductResults() {
        return isDisplayed(resultsText);
    }

    public void openFirstProduct() {
        firstVisible(productLinks).click();
    }
}