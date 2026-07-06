package com.automationexercise.listeners;

import com.automationexercise.base.BaseTest;
import com.automationexercise.utilities.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        BaseTest baseTest = (BaseTest) result.getInstance();


        ScreenshotUtils.captureScreenshot(
                baseTest.getDriver(),
                result.getName());

    }
}