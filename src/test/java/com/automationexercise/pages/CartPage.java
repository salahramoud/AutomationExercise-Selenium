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

public class CartPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(CartPage.class);

    public CartPage(WebDriver driver)
    {
        super(driver);
    }

    private final By shoppingCartHeadLocator = By.xpath("//li[normalize-space(text())='Shopping Cart']");

    private final By cartRows = By.cssSelector("#cart_info tbody tr");

    private final By checkoutButton=By.xpath("//a[normalize-space(text())='Proceed To Checkout']");


    private final By registerCheckoutButton=By.xpath("//u[normalize-space(text())='Register / Login']");



    @Step("Verify Shopping Cart page is displayed")
    public boolean isCartPageDisplayed()
    {
        logger.info("Verifying Shopping Cart page is displayed");

        return isDisplayed(shoppingCartHeadLocator);
    }

    @Step("Verify cart contains {size} products")
    public boolean hasExpectedNumberOfProducts(int expectedSize)
    {
        int actualSize = findAll(cartRows).size();

        logger.info("Verifying number of products in cart. Expected: {}, Actual: {}",
                expectedSize, actualSize);

        return actualSize == expectedSize;
    }

    @Step("Proceed to checkout")
    public CheckoutPage clickCheckoutButton()
    {
        logger.info("Clicking Proceed To Checkout button");

        click(checkoutButton);
        return new CheckoutPage(driver);
    }

    @Step("Choose Register / Login during checkout")
    public LoginPage clickRegisterCheckoutButton()
    {
        logger.info("Clicking Register / Login button from Checkout page");

        click(registerCheckoutButton);
        return new LoginPage(driver);
    }


}
