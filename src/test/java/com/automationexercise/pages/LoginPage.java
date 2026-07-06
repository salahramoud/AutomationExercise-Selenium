package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    private final By loginEmailInput = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordInput = By.cssSelector("input[data-qa='login-password']");
    private final By loginSubmitButton = By.cssSelector("[data-qa='login-button']");

    private final By signupNameInput = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailInput = By.cssSelector("input[data-qa='signup-email']");
    private final By signupSubmitButton = By.cssSelector("[data-qa='signup-button']");


    private final By loginToYourAccountHeading =
            By.xpath("//h2[text()='Login to your account']");


    @Step("Register a new user with name: {name}")
    public SignupPage signup(String name ,String email)
    {
        logger.info("Registering a new user");

        logger.info("Entering signup name: {}", name);
        type(signupNameInput,name);

        logger.info("Entering signup email: {}", email);
        type(signupEmailInput,email);

        logger.info("Clicking Signup button");
        click(signupSubmitButton);
        return new SignupPage(driver);
    }

    @Step("Login with email: {email}")
    public HomePage login(String email ,String pass)
    {
        logger.info("Entering email: {}", email);
        type(loginEmailInput,email);

        logger.info("Entering password");
        type(loginPasswordInput,pass);

        logger.info("Clicking Login button");
        click(loginSubmitButton);
        return new HomePage(driver);
    }

    @Step("Verify the Login page is displayed")
    public boolean isLoginPageDisplayed()
    {
        logger.info("Verifying Login page is displayed");

        return isDisplayed(loginToYourAccountHeading);
    }








}
