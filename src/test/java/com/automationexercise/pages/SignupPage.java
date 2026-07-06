package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.enums.Gender;
import com.automationexercise.models.User;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class SignupPage extends BasePage {


    private static final Logger logger =
            LoggerUtils.getLogger(SignupPage.class);

    public SignupPage(WebDriver driver)
    {
        super(driver);
    }


    private final By mrRadioButton = By.id("id_gender1");
    private final By mrsRadioButton = By.id("id_gender2");

    private final By signupNameInput = By.id("name");
    private final By signupPasswordInput = By.id("password");

    private final By dayDropDown = By.id("days");
    private final By monthDropDown = By.id("months");
    private final By yearDropDown = By.id("years");


    private final By newsLetterButton = By.id("newsletter");
    private final By specialOffersButton = By.id("optin");


    private final By addressFirstNameInput = By.id("first_name");
    private final By addressLastNameInput = By.id("last_name");
    private final By addressCompanyNameInput = By.id("company");
    private final By addressOneInput = By.id("address1");
    private final By addressTwoInput = By.id("address2");


    private final By countryDropDown = By.id("country");


    private final By stateInputLocator = By.id("state");
    private final By cityInputLocator = By.id("city");
    private final By zipCodeInputLocator = By.id("zipcode");
    private final By mobileNumberInputLocator = By.id("mobile_number");


    private final By createAccountButtonLocator = By.cssSelector("button[data-qa='create-account']");

    private final By accountCreatedMessage =By.cssSelector("[data-qa=account-created]");
    private final By continueButton =By.cssSelector("[data-qa=continue-button]");


    @Step("Fill user information")
    public SignupPage fillUserInformation(User user)
    {
        setGender(user.getGender());

        setName(user.getName());

        setPassword(user.getPassword());

        setBirthDate(
                user.getBirthDay(),
                user.getBirthMonth(),
                user.getBirthYear());

        acceptNewsletterAndOffers();

        setAddressInfo(
                user.getFirstName(),
                user.getLastName(),
                user.getCompany(),
                user.getAddress1(),
                user.getAddress2());

        selectCountry(user.getCountry());

        setStateAndCity(
                user.getState(),
                user.getCity());

        setZipCode(user.getZipCode());

        setMobile(user.getMobile());

        return this;
    }

    @Step("Select gender: {gender}")
    public SignupPage setGender(Gender gender)
    {
        logger.info("Selecting gender: {}", gender);

        if (gender == Gender.MR)
        {
            click(mrRadioButton);
        }
        else if (gender == Gender.MRS)
        {
            click(mrsRadioButton);
        }
        else
        {
            logger.error("Invalid gender: {}", gender);
            throw new IllegalArgumentException("Invalid gender: " + gender);
        }

        return this;
    }


    @Step("Enter account name")
    public SignupPage setName (String name)
    {
        logger.info("Entering account name");

        type(signupNameInput,name);
        return this;
    }
    @Step("Enter account password")
    public SignupPage setPassword (String pass)
    {
        logger.info("Entering account password");

        type(signupPasswordInput,pass);
        return this;
    }

    @Step("Select birth date: {day}-{month}-{year}")
    public SignupPage setBirthDate(String day,
                                   String month,
                                   String year)
    {
        logger.info("Selecting date of birth");

        selectByVisibleText(dayDropDown, day);
        selectByVisibleText(monthDropDown, month);
        selectByVisibleText(yearDropDown, year);

        return this;
    }

    @Step("Subscribe to newsletter and special offers")
    public SignupPage acceptNewsletterAndOffers()
    {
        logger.info("Subscribing to newsletter and special offers");

        click(newsLetterButton);
        click(specialOffersButton);
        return this;
    }


    @Step("Enter address information")
    public SignupPage setAddressInfo(String firstName,
                                     String lastName,
                                     String company,
                                     String address1,
                                     String address2)
    {
        logger.info("Entering address information");

        type(addressFirstNameInput,firstName);
        type(addressLastNameInput,lastName);
        type(addressCompanyNameInput,company);
        type(addressOneInput,address1);
        type(addressTwoInput,address2);
        return this;
    }



    @Step("Select country: {country}")
    public SignupPage selectCountry(String country)
    {
        logger.info("Selecting country: {}", country);

        selectByVisibleText(countryDropDown, country);
        return this;
    }

    @Step("Enter state and city")
    public SignupPage setStateAndCity(String state,
                                      String city)
    {
        logger.info("Entering state and city");

        type(stateInputLocator, state);
        type(cityInputLocator, city);

        return this;
    }

    @Step("Enter zip code")
    public SignupPage setZipCode(String zip)
    {
        logger.info("Entering zip code");

        type(zipCodeInputLocator,zip);
        return this;
    }
    @Step("Enter mobile number")
    public SignupPage setMobile(String mobile)
    {
        logger.info("Entering mobile number");

        type(mobileNumberInputLocator,mobile);
        return this;
    }

    @Step("Create account")
    public SignupPage createAccount()
    {
        logger.info("Creating new account");

        click(createAccountButtonLocator);
        return new SignupPage(driver);
    }


    @Step("Verify the Account is Created")
    public boolean isAccountCreatedDisplayed()
    {
        logger.info("Verifying account created message is displayed");

        return isDisplayed(accountCreatedMessage);
    }

    public HomePage clickContinueButton()
    {
        logger.info("Clicking Continue button");

        click(continueButton);
        return new HomePage(driver);
    }





}
