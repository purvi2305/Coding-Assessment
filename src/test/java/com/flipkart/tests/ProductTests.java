package com.flipkart.tests;

import com.flipkart.base.BaseTest;
import com.flipkart.pages.HomePage;
import com.flipkart.pages.ProductDetailsPage;
import com.flipkart.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTests extends BaseTest {

    @Test(description = "TC-007 - Verify product details from search results",
            groups = {"regression"})
    public void verifyProductDetailsFromSearchResults() {

        boolean passed = false;

        try {
            setUp();

            HomePage home = new HomePage(driver);
            SearchResultsPage results = new SearchResultsPage(driver);
            ProductDetailsPage product = new ProductDetailsPage(driver);

            //Search the product
            home.searchProduct("iPhone");

            Assert.assertTrue(
                    results.hasProductResults(),
                    "Search results should be displayed."
            );

            String parentWindow = driver.getWindowHandle();
            // Click on first displayed product
            results.openFirstProduct();

            //New tab for product
            product.switchToProductTab(parentWindow);

            Assert.assertTrue(
                    product.isProductDetailsDisplayed(),
                    "Product details page should be displayed."
            );

            Assert.assertTrue(
                    product.getProductName().length() > 0,
                    "Product name should be displayed."
            );

            passed = true;

        } finally {
            if (!passed) {
                captureFailureScreenshot("verifyProductDetailsFromSearchResults");
            }
            tearDown();
        }
    }
}
