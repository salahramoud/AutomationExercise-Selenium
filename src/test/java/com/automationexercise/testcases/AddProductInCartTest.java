package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddProductInCartTest extends BaseTest {


    @Test(enabled = false)
    public void shouldBeAbleToAddProductsToCart()
    {
        HomePage homePage=new HomePage(driver);

        boolean hasExpectedProducts=homePage
                .loadHomePage()
                .clickProductsButton()
                .addProductToCart(1)
                .clickContinueShopping()
                .addProductToCart(2)
                .clickViewCartButton()
                .hasExpectedNumberOfProducts(2);


        Assert.assertTrue(hasExpectedProducts);



    }
}
