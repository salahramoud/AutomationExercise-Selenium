package com.automationexercise.pages;

import com.automationexercise.base.BasePage;
import com.automationexercise.utilities.LoggerUtils;
import io.qameta.allure.Step;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage extends BasePage {

    private static final Logger logger =
            LoggerUtils.getLogger(ProductsPage.class);

    public ProductsPage(WebDriver driver)
    {
        super(driver);
    }


    private final By searchProductField = By.id("search_product");
    private final By searchProductButton =  By.id("submit_search");
    private final By seachedProductsTitle =By.cssSelector(".title.text-center");


    private final By searchedProducts = By.cssSelector(".features_items .productinfo p");

    private final By continueShoppingButton =By.xpath("//button[text()='Continue Shopping']");
    private final By continueViewCartButton =By.xpath("//u[text()='View Cart']");

    private final By products =
            By.cssSelector(".features_items .product-image-wrapper");
    private final By viewProductButton =
            By.cssSelector(".choose a");



    @Step("Search for product {productName}")
    public ProductsPage searchProduct(String productName)
    {
        logger.info("Searching for product: {}", productName);

        type(searchProductField, productName);
        click(searchProductButton);

        return this;
    }


    public boolean isSearchedProductsTitleDisplayed()
    {
        logger.info("Verifying SEARCHED PRODUCTS title is displayed");

        return isDisplayed(seachedProductsTitle);
    }

    public boolean areAllProductsRelatedTo(String productName)
    {
        logger.info("Verifying all displayed products match: {}", productName);


        List<WebElement> products =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchedProducts));

        for (WebElement product : products) {

            if (!product.getText().toLowerCase()
                    .contains(productName.toLowerCase()))
            {
                logger.warn("Product '{}' does not match '{}'",
                        product.getText(),
                        productName);

                return false;
            }
        }
        logger.info("All displayed products match the search keyword");

        return true;
    }

    @Step("Add product number {index} to cart")
    public ProductsPage addProductToCart(int index)
    {
        logger.info("Adding product {} to cart", index);

        removeAdvertisements();

        List<WebElement> allProducts = findAll(products);

        WebElement product = allProducts.get(index - 1);
        scrollToElement(product);

        hoverOver(product);


        WebElement addButton = wait.until(
                ExpectedConditions.visibilityOf(
                        product.findElement(
                                By.cssSelector(".product-overlay a.add-to-cart"))));
        addButton.click();

        logger.info("Product {} added to cart successfully", index);

        return this;
    }

    @Step("Click Continue Shopping")
    public ProductsPage clickContinueShopping ()
    {
        logger.info("Continuing shopping");

        click(continueShoppingButton);
        return this;
    }

    @Step("Open Shopping Cart")
    public CartPage clickViewCartButton ()
    {
        logger.info("Navigating to Cart page");

        click(continueViewCartButton);
        return new CartPage(driver);
    }

}
