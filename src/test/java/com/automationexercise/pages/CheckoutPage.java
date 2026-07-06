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

public class CheckoutPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(CheckoutPage.class);


    public CheckoutPage(WebDriver driver)
    {
        super(driver);
    }

    private final By addressDetailsTitle =
            By.xpath("//h2[contains(text(),'Address Details')]");

    private final By reviewOrderTitle =
            By.xpath("//h2[contains(text(),'Review Your Order')]");


    private final By orderMessageField = By.className("form-control");


    private final By placeOrderButton=By.xpath("//a[normalize-space(text())='Place Order']");




    @Step("Verify Address Details section")
    public boolean isAddressDetailsDisplayed()
    {
        logger.info("Verifying Address Details section is displayed");

        return isDisplayed(addressDetailsTitle);
    }

    @Step("Verify Review Order section")
    public boolean isReviewOrderDisplayed()
    {
        logger.info("Verifying Review Your Order section is displayed");

        return isDisplayed(reviewOrderTitle);
    }

    @Step("Enter order comment")
    public CheckoutPage writeOrderMessage(String message)
    {
        logger.info("Entering order message");

        type(orderMessageField,message);
        return this;
    }

    @Step("Place order")
    public PaymentPage clickPlaceOrder()
    {
        logger.info("Clicking Place Order button");

        click(placeOrderButton);
        return new PaymentPage(driver);
    }
}
