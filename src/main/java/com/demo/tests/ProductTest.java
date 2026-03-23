package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.HomePage;
import com.demo.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;


public class ProductTest extends BaseTest {

    @Test
    public void addToCartTest() {
        ProductPage productPage = new ProductPage(driver);

        productPage.clickFirstProduct();

        productPage.enterEmail("Demo1990@demo.com");
        productPage.enterName("Jincy");
        productPage.RecipientName("Jincy");
        productPage.RecipientEmail("Demo1990@demo.com");

        productPage.addProductToCart();

        // Verify if added to cart
        Assert.assertTrue(productPage.isAddedToCart(), "Product was not added to cart!");
    }
}