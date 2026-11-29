package com.flipkart.pages;
import com.flipkart.base.BasePage;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class CartPage extends BasePage {

    public CartPage(WebDriver driver) { super(driver); }
    public void openCart() { driver.get("https://www.flipkart.com/viewcart"); }

    public boolean hasCartContent() {
        String text = normalize(driver.findElement(By.xpath("//div[contains(text(),'Apple iPhone 17 (Black, 256 GB)')]")).getText());
        return text.contains("Apple iPhone 17 (Black, 256 GB)");
    }

}