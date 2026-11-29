package com.flipkart.pages;
import com.flipkart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
public class HomePage extends BasePage {
    private By searchBox = By.name("q");
    private By logo = By.cssSelector("a[aria-label*='Flipkart'], a[href='/']");
    public HomePage(WebDriver driver) { super(driver); }
    public boolean isHomePageDisplayed() {
        if (isDisplayed(searchBox)) return true;
        if (isDisplayed(logo)) return true;
        return driver.getTitle().toLowerCase().contains("flipkart");
    }
    public void searchProduct(String keyword) {
        type(searchBox, keyword);
        waitForVisible(searchBox).sendKeys(Keys.ENTER);
    }
}