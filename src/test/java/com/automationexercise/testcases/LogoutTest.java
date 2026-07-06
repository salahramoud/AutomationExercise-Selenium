package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.HomePage;
import com.automationexercise.utilities.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class LogoutTest extends BaseTest {



    @Test(enabled = false)
    public void shouldBeAbleTogLogout()
    {


        HomePage homePage=new HomePage(driver);
        boolean isLoginHeadDisplayed =homePage
                .loadHomePage()
                .goToLoginPage()
                .login(ConfigUtils.getInstance().getEmail(),ConfigUtils.getInstance().getPassword())
                .clickLogout()
                .isLoginPageDisplayed();

        Assert.assertTrue(isLoginHeadDisplayed,
                "The Login page should be displayed after successful logout.");



    }
}
