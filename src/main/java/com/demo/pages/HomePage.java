package com.demo.pages;  // Package matches folder

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;  // WebDriver reference

    // Locators
    By searchBox = By.id("small-searchterms");
    By searchBtn = By.cssSelector("input[value='Search']");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;  // Pass driver from test
    }

    // Action: Search a product
    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);  // Type product name
        driver.findElement(searchBtn).click();           // Click search button
    }
}