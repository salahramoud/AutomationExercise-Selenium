package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.utilities.ConfigUtils;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(HomePage.class);

    public HomePage(WebDriver driver)
    {
        super(driver);
    }


    private final By homeButton =By.xpath("//a[normalize-space(text())='Home']");
    private final By signupLoginButton = By.xpath("//a[contains(text(),'Signup / Login')]");


    private final By loggedInMessage = By.xpath("//a[contains(text(),'Logged in as')]");


    private final By logoutButton  =By.xpath( "//*[normalize-space(text())='Logout']");
    private final By productsButton  =By.xpath( "//*[normalize-space(text())='Products']");
    private final By cartButton=By.xpath("//a[normalize-space(text())='Cart']");


    private final By deleteAccountButton= By.cssSelector("a[href='/delete_account']");



    @Step("Open Automation Exercise home page")
    public HomePage loadHomePage()
    {
        logger.info("Opening Automation Exercise website");
        driver.get(ConfigUtils.getInstance().getBaseUrl());
        return this;
    }
    @Step("Navigate to Login page")
    public LoginPage goToLoginPage()
    {
        logger.info("Clicking Signup/Login button");

        find(signupLoginButton).click();
        return new LoginPage(driver);

    }
    @Step("Verify logged in username")
    public String getLoggedInMessage()
    {
        logger.info("Getting logged in user message");
        return getText(loggedInMessage);
    }

    @Step("Logout")
    public LoginPage clickLogout()
    {
        logger.info("Clicking Logout button");
        click(logoutButton);
        return new LoginPage(driver);

    }
    @Step("Navigate to Products page")
    public ProductsPage clickProductsButton()
    {
        logger.info("Navigating to Products page");
        click(productsButton);
        return new ProductsPage(driver);
    }

    @Step("Navigate to Cart page")
    public CartPage clickCartButton()
    {
        logger.info("Navigating to Cart page");
        click(cartButton);
        return new CartPage(driver);
    }

    public boolean isHomePageDisplayed()
    {
        logger.info("Verifying Home page is displayed");
        return isDisplayed(homeButton);
    }

    @Step("Delete Account")
    public DeleteAccountPage clickDeleteAccountButton()
    {
        logger.info("Clicking Delete Account button");
        click(deleteAccountButton);
        return new DeleteAccountPage(driver);
    }

    @Step("Verifying Signup/Login button is displayed")
    public boolean isSignupLoginDisplayed()
    {
        logger.info("Verifying Signup/Login button is displayed");
        return isDisplayed(signupLoginButton);
    }




}
