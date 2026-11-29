package com.flipkart.base;

import com.flipkart.config.ConfigReader;
import com.flipkart.driver.DriverFactory;
import com.flipkart.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;

public class BaseTest {

    protected WebDriver driver;

    // Called explicitly from each @Test method.
    protected void setUp() {
        DriverFactory.initializeDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.getProperty("base.url"));
    }

    // Called explicitly from each @Test method's finally block.
    protected void tearDown() {
        try {
            DriverFactory.quitDriver();
        } finally {
            driver = null;
        }
    }

    protected void captureFailureScreenshot(String testName) {
        if (driver == null) {
            return;
        }

        try {
            String screenshotPath = ScreenshotUtils.capture(driver, testName);
            System.out.println("Failure screenshot: " + screenshotPath);
        } catch (Exception e) {
            System.err.println("Could not capture failure screenshot: "
                    + e.getMessage());
        }
    }
}
