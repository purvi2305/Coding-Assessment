package com.flipkart.tests;

import com.flipkart.base.BaseTest;
import com.flipkart.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTests extends BaseTest {

    @Test(description = "TC-001 - Verify that the Flipkart homepage loads successfully",
            groups = {"smoke", "regression"})
    public void verifyHomePageLoadsSuccessfully() {
        boolean passed = false;

        try {
            setUp();

            HomePage home = new HomePage(driver);
            Assert.assertTrue(home.isHomePageDisplayed(),
                    "Flipkart homepage should load successfully.");

            passed = true;
        } finally {
            if (!passed) {
                captureFailureScreenshot("verifyHomePageLoadsSuccessfully");
            }
            tearDown();
        }
    }
}
