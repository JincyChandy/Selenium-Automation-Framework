package com.demo.listeners;

import com.demo.base.BaseTest;
import com.demo.utils.ScreenshotUtil;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("Test Failed: " + result.getName());

        // get driver from BaseTest
        BaseTest test = (BaseTest) result.getInstance();

        ScreenshotUtil.captureScreenshot(test.driver, result.getName());
    }
    @Override
    public void onTestStart(ITestResult result) {

        System.out.println("Test Started: " + result.getName());

        // get driver from BaseTest
        BaseTest test = (BaseTest) result.getInstance();

        ScreenshotUtil.captureScreenshot(test.driver, result.getName());
    }
}