package com.automationexercise.base;

import com.automationexercise.factory.DriverFactory;
import com.automationexercise.listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;


@Listeners(TestListener.class)
public class BaseTest {

    protected WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setUp()
    {
        driver =new DriverFactory().intializeDriver();

    }

    @AfterMethod
    public void tearDown()
    {
        driver.quit();
    }


}
