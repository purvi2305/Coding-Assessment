package com.flipkart.utils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
public class ScreenshotUtils {
    public static String capture(WebDriver driver, String testName) {
        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path folder = Path.of("target", "screenshots");
            Files.createDirectories(folder);
            String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            Path destination = folder.resolve(testName + "_" + time + ".png");
            Files.copy(source.toPath(), destination);
            return destination.toAbsolutePath().toString();
        } catch (Exception e) { throw new RuntimeException("Screenshot failed", e); }
    }
}