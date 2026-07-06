package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPlacedPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(OrderPlacedPage.class);

    public OrderPlacedPage(WebDriver driver)
    {
        super(driver);
    }


    private final By orderPlacedMessage =
            By.xpath("//b[text()='Order Placed!']");

    private final By orderSuccessMessage =
            By.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]");

    private final By continueButton =
            By.cssSelector("[data-qa='continue-button']");

    private final By downloadInvoiceButton =
            By.xpath("//a[contains(text(),'Download Invoice')]");




    @Step("Verify order confirmation message")
    public String getOrderSuccessMessage()
    {
        logger.info("Getting order placed success message");

        //removeAdvertisements();
        return getText(orderSuccessMessage);
    }


    @Step("Continue after order placement")
    public HomePage clickContinueAfterOrder()
    {
        logger.info("Clicking Continue button after successful order placement");

        click(continueButton);
        return new HomePage(driver);
    }

}
