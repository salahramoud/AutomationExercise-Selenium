package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductsPage;
import com.automationexercise.utilities.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchProductTest extends BaseTest {


    @Test(enabled = false)
    public void shouldSearchProduct() {

        String product = ConfigUtils.getInstance().getSearchProduct();

        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage
                .loadHomePage()
                .clickProductsButton()
                .searchProduct(product);

        Assert.assertTrue(productsPage.isSearchedProductsTitleDisplayed());

        Assert.assertTrue(productsPage.areAllProductsRelatedTo(product));
    }
}
