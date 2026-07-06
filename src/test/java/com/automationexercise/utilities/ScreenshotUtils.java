package com.automationexercise.utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ScreenshotUtils {

    public static void captureScreenshot(WebDriver driver ,String testName) {

        File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File destinationFile = new File("screenshots/" + testName + ".png");


        try {
            FileUtils.copyFile(sourceFile,destinationFile);

            InputStream is = new FileInputStream(destinationFile);

            Allure.addAttachment(
                    testName,
                    is);


        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot", e);
        }


    }


}