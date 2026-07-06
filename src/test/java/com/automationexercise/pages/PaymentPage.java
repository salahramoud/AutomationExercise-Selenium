package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.models.PaymentCard;
import com.automationexercise.models.User;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(PaymentPage.class);

    public PaymentPage(WebDriver driver)
    {
        super(driver);
    }

    private final By nameOnCardInput= By.cssSelector("[data-qa=name-on-card]");

    private final By cardNumberInput= By.cssSelector("[data-qa=card-number]");

    private final By cvcInput= By.cssSelector("[data-qa=cvc]");
    private final By expiryMonthInput= By.cssSelector("[data-qa=expiry-month]");
    private final By expiryYearInput= By.cssSelector("[data-qa=expiry-year]");
    private final By payButton= By.cssSelector("[data-qa=pay-button]");

    @Step("Fill Payment information")
    public PaymentPage fillPaymentInformation(PaymentCard paymentCard)
    {
        setNameOnCard(paymentCard.getNameOnCard());
        setCardNumber(paymentCard.getCardNumber());
        setCVC(paymentCard.getCvc());
        setExpiryMonth(paymentCard.getExpiryMonth());
        setExpiryYear(paymentCard.getExpiryYear());

        return this;


    }


    public PaymentPage setNameOnCard(String name)
    {
        logger.info("Entering card holder name");

        type(nameOnCardInput, name);

        return this;
    }

    public PaymentPage setCardNumber(String cardNumber)
    {
        logger.info("Entering card number");

        type(cardNumberInput, cardNumber);

        return this;
    }

    public PaymentPage setCVC(String cvc)
    {
        logger.info("Entering CVC");

        type(cvcInput, cvc);

        return this;
    }

    public PaymentPage setExpiryMonth(String month)
    {
        logger.info("Entering expiry month");

        type(expiryMonthInput, month);

        return this;
    }

    public PaymentPage setExpiryYear(String year)
    {
        logger.info("Entering expiry year");

        type(expiryYearInput, year);

        return this;
    }

    @Step("Confirm payment")
    public OrderPlacedPage clickPayButton()
    {
        logger.info("Clicking Pay and Confirm Order button");

        click(payButton);

        return new OrderPlacedPage(driver);
    }
}








