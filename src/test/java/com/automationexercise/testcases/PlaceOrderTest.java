package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.constants.Messages;
import com.automationexercise.enums.Gender;
import com.automationexercise.factory.PaymentCardFactory;
import com.automationexercise.factory.UserFactory;
import com.automationexercise.models.PaymentCard;
import com.automationexercise.models.User;
import com.automationexercise.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceOrderTest extends BaseTest {


    @Test(groups ="E2E" ,enabled = true)
    public void shouldBeAbleToPlaceOrderAfterRegisterDuringCheckout() {

        User user = UserFactory.createUser();
        PaymentCard paymentCard = PaymentCardFactory.createPaymentCard();



        // Home Page
        HomePage homePage = new HomePage(driver);

        homePage.loadHomePage();

        Assert.assertTrue(homePage.isHomePageDisplayed());

        // Products Page
        ProductsPage productsPage = homePage.clickProductsButton();


        // Add Products
        productsPage.addProductToCart(1);
        productsPage.clickContinueShopping();

        productsPage.addProductToCart(2);

        // Cart
        CartPage cartPage = productsPage.clickViewCartButton();

        Assert.assertTrue(cartPage.isCartPageDisplayed());

        Assert.assertTrue(cartPage.hasExpectedNumberOfProducts(2));

        // Checkout
        cartPage.clickCheckoutButton();


        // Login Page
        LoginPage loginPage = cartPage.clickRegisterCheckoutButton();


        // Signup
        SignupPage signupPage =
                loginPage.signup(user.getName(),user.getEmail());

        signupPage
                .fillUserInformation(user)
                .createAccount();


        Assert.assertTrue(
                signupPage.isAccountCreatedDisplayed());

        // Continue
        homePage = signupPage.clickContinueButton();

        Assert.assertEquals(
                homePage.getLoggedInMessage(),
                Messages.LOGIN_SUCCESS);

        // Cart Again
        cartPage = homePage.clickCartButton();

        CheckoutPage checkoutPage = cartPage.clickCheckoutButton();

        Assert.assertTrue(
                checkoutPage.isAddressDetailsDisplayed());

        Assert.assertTrue(
                checkoutPage.isReviewOrderDisplayed());



        // Place Order
        PaymentPage paymentPage =
                checkoutPage
                        .writeOrderMessage("First Automation Order")
                        .clickPlaceOrder();


        OrderPlacedPage orderPlacedPage=paymentPage
                .fillPaymentInformation(paymentCard)
                .clickPayButton();

        Assert.assertTrue(
                orderPlacedPage.getOrderSuccessMessage()
                        .contains(Messages.ORDER_SUCCESS));

        homePage =orderPlacedPage.clickContinueAfterOrder();



        // Delete Account
        DeleteAccountPage deleteAccountPage =
                homePage.clickDeleteAccountButton();

        Assert.assertEquals(
                deleteAccountPage.getAccountDeletedMessage(),
                Messages.ACCOUNT_DELETED);

        homePage = deleteAccountPage.clickContinueAfterDeletion();

        Assert.assertTrue(
                homePage.isSignupLoginDisplayed());
    }



}
