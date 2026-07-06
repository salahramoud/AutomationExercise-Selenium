package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteAccountPage extends BasePage {


    private static final Logger logger =
            LoggerUtils.getLogger(DeleteAccountPage.class);

    public DeleteAccountPage (WebDriver driver)
    {
        super(driver);
    }

    private final By accountDeletedMessage =
            By.cssSelector("[data-qa=account-deleted]");


    private final By deleteContinueButton =
            By.cssSelector("[data-qa='continue-button']");


    @Step("Verify account deletion message")
    public String getAccountDeletedMessage()
    {
        logger.info("Getting account deletion confirmation message");

        return getText(accountDeletedMessage);
    }

    @Step("Continue after account deletion")
    public HomePage clickContinueAfterDeletion()
    {
        logger.info("Clicking Continue button after account deletion");

        click(deleteContinueButton);
        return new HomePage(driver);
    }


}
