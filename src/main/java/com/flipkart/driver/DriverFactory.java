package com.flipkart.driver;

import com.flipkart.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<WebDriver>();

    public static void initializeDriver() {
        String browser = ConfigReader.getProperty("browser");
        boolean headless = Boolean.parseBoolean(
                ConfigReader.getProperty("headless"));

        WebDriver webDriver = null;

        try {
            if (browser.equalsIgnoreCase("chrome")) {
                ChromeOptions options = new ChromeOptions();

                if (headless) {
                    options.addArguments("--headless=new");
                }

                options.addArguments("--disable-notifications");
                options.addArguments("--start-maximized");
                webDriver = new ChromeDriver(options);

            } else if (browser.equalsIgnoreCase("firefox")) {
                FirefoxOptions options = new FirefoxOptions();

                if (headless) {
                    options.addArguments("-headless");
                }

                webDriver = new FirefoxDriver(options);

            } else {
                throw new RuntimeException("Unsupported browser: " + browser);
            }

            webDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
            webDriver.manage().timeouts().pageLoadTimeout(
                    Duration.ofSeconds(
                            ConfigReader.getIntProperty("page.load.timeout")));

            driver.set(webDriver);

        } catch (RuntimeException e) {
            if (webDriver != null) {
                try {
                    webDriver.quit();
                } catch (Exception ignored) {
                    // Preserve the original initialization error.
                }
            }
            driver.remove();
            throw e;
        }
    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new RuntimeException(
                    "WebDriver is not initialized. Call setUp() first.");
        }
        return driver.get();
    }

    public static void quitDriver() {
        WebDriver webDriver = driver.get();

        try {
            if (webDriver != null) {
                webDriver.quit();
            }
        } finally {
            driver.remove();
        }
    }
}
