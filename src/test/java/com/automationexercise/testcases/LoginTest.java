package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.constants.Messages;
import com.automationexercise.pages.HomePage;
import com.automationexercise.utilities.ConfigUtils;
import com.automationexercise.utilities.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


    @Test(retryAnalyzer = RetryAnalyzer.class ,enabled = false)
    public void shouldBeAbleToLoginWithEmailAndPassword()
    {
        HomePage homePage=new HomePage(driver);
        String actualMessage =homePage.
                loadHomePage()
                .goToLoginPage()
                .login(ConfigUtils.getInstance().getEmail(), ConfigUtils.getInstance().getPassword())
                .getLoggedInMessage();


        Assert.assertEquals(
                actualMessage,
                Messages.LOGIN_SUCCESS);
    }
}
