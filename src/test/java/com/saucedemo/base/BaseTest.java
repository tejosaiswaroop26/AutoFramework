package com.saucedemo.base;

import com.saucedemo.utils.DriverManager;
import com.saucedemo.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtils.captureScreenshot(DriverManager.getDriver(), result.getName());
        }
        DriverManager.quitDriver();
    }
}
