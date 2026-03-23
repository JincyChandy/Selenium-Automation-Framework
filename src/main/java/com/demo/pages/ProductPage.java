package com.demo.pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;   // WebDriver instance

    By email = By.id("giftcard_2_SenderEmail");
    By name = By.id("giftcard_2_SenderName");
    By RName = By.id("giftcard_2_RecipientName");
    By Remail = By.id("giftcard_2_RecipientEmail");

    // Constructor to initialize driver
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click the first product on the page
    public void clickFirstProduct() {
        // Create a WebDriverWait object (wait up to 10 seconds)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the first product link is clickable
        WebElement firstProduct = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".product-item a"))
        );

        // Click the product
        firstProduct.click();
    }

    // Add product to cart
    public void addProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='Add to cart']")));
        // Scroll into view just in case
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCartButton);
        addToCartButton.click();
    }

    // Check if product was successfully added to cart
    public boolean isAddedToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the success notification appears
        WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".bar-notification.success"))
        );

        // Return true if the success message contains "The product has been added"
        return successMessage.getText().contains("The product has been added");
    }

    public void enterEmail(String user) {
        driver.findElement(email).sendKeys(user);
    }

    public void enterName(String user) {
        driver.findElement(name).sendKeys(user);
}
    public void RecipientName(String user) {
        driver.findElement(RName).sendKeys(user);
    }

    public void RecipientEmail(String user) {
        driver.findElement(Remail).sendKeys(user);
    }
}