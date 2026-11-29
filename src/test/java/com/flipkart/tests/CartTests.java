package com.flipkart.tests;

import com.flipkart.base.BaseTest;
import com.flipkart.pages.CartPage;
import com.flipkart.pages.HomePage;
import com.flipkart.pages.ProductDetailsPage;
import com.flipkart.pages.SearchResultsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTests extends BaseTest {

    @Test(description = "TC-009 - Verify an available product can be added to cart",
            groups = {"regression", "cart"})
    public void verifyAvailableProductCanBeAddedToCart() {

        boolean passed = false;

        try {
            setUp();

            HomePage home = new HomePage(driver);
            SearchResultsPage results = new SearchResultsPage(driver);
            ProductDetailsPage product = new ProductDetailsPage(driver);
            CartPage cart = new CartPage(driver);

            //Search product
            home.searchProduct("iPhone");

            Assert.assertTrue(
                    results.hasProductResults(),
                    "Search results should be displayed."
            );

            String parentWindow = driver.getWindowHandle();
            results.openFirstProduct();

            //New tab opened for product
            product.switchToProductTab(parentWindow);

            Assert.assertTrue(
                    product.isProductDetailsDisplayed(),
                    "Product details page should be displayed."
            );


            Assert.assertTrue(
                    product.isAddToCartAvailable(),
                    "Add to Cart should be available."
            );

            //Product added to cart
            product.clickAddToCart();
            cart.openCart();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//div[contains(text(),'Remove')]")
                    )
            );

            Assert.assertTrue(
                    cart.hasCartContent(),
                    "Cart should display its contents or a valid cart state."
            );


            passed = true;

        } finally {
            if (!passed) {
                captureFailureScreenshot("verifyAvailableProductCanBeAddedToCart");
            }
            tearDown();
        }
    }
}
