package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.utilities.LoggerUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(ProductDetailsPage.class);

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    private final By addToCartButton =
            By.xpath("//button[contains(text(),'Add to cart')]");

    private final By continueShoppingButton =
            By.xpath("//button[text()='Continue Shopping']");

    private final By viewCartButton =
            By.xpath("//u[text()='View Cart']");

    public ProductDetailsPage addToCart()
    {
        logger.info("Adding product to cart");

        click(addToCartButton);
        return this;
    }

    public ProductsPage clickContinueShopping()
    {
        logger.info("Clicking Continue Shopping button");

        click(continueShoppingButton);
        return new ProductsPage(driver);
    }

    public CartPage clickViewCart()
    {
        logger.info("Navigating to Cart page");

        click(viewCartButton);
        return new CartPage(driver);
    }
}
