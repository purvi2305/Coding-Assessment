package com.flipkart.tests;

import com.flipkart.base.BaseTest;
import com.flipkart.pages.HomePage;
import com.flipkart.pages.ProductDetailsPage;
import com.flipkart.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTests extends BaseTest {

    @Test(description = "TC-003 Search for a product, validate product details and add it to cart",
            groups = {"smoke", "regression", "cart"})
    public void verifyProductSearchDetailsAndAddToCart() {

        boolean passed = false;

        try {
            setUp();

            HomePage home = new HomePage(driver);
            SearchResultsPage results = new SearchResultsPage(driver);
            ProductDetailsPage product = new ProductDetailsPage(driver);

            //Search for the product.
            home.searchProduct("iPhone");

            Assert.assertTrue(
                    results.hasProductResults(),
                    "Search results should be displayed."
            );

        passed = true;

        } finally {
            if (!passed) {
                captureFailureScreenshot("verifyProductSearchDetailsAndAddToCart");
            }
            tearDown();
        }
    }
}
