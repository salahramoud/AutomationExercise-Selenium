package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.enums.Gender;
import com.automationexercise.factory.UserFactory;
import com.automationexercise.models.User;
import com.automationexercise.pages.HomePage;
import com.automationexercise.utilities.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {


    @Test(enabled = false)
    public void shouldBeAbleToSignup()
    {
        User user = UserFactory.createUser();

        HomePage homePage=new HomePage(driver);
        boolean isAccountCreated =homePage
                .loadHomePage()
                .goToLoginPage()
                .signup(user.getName(), user.getEmail())
                .fillUserInformation(user)
                .createAccount()
                .isAccountCreatedDisplayed();


        Assert.assertTrue(isAccountCreated);
    }

}
