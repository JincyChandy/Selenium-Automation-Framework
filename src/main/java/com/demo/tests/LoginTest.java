package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);

        login.clickLoginLink();
        login.enterEmail("Demo1990@demo.com");
        login.enterPassword("Test@123");
        login.clickLogin(); //test

        Assert.assertTrue(login.isLoggedIn(), "Login failed!");
    }
}