package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.*;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    private ConfigReader config = new ConfigReader();
    private ProductsPage productsPage;

    @BeforeMethod
    public void login() {
        LoginPage loginPage = new LoginPage(driver);
        productsPage = loginPage.login(
            config.getProperty("valid.username"), 
            config.getProperty("valid.password")
        );
    }

    @Test(priority = 1, description = "Verify complete checkout process")
    public void testCompleteCheckoutProcess() {
        // Add a product to cart
        productsPage.addProductToCart("Sauce Labs Fleece Jacket");
        
        // Go to cart page
        CartPage cartPage = productsPage.clickCartIcon();
        
        // Start checkout
        CheckoutPage checkoutPage = cartPage.clickCheckout();
        
        // Fill checkout information
        checkoutPage.fillCheckoutInformation(
            config.getProperty("checkout.firstname"),
            config.getProperty("checkout.lastname"),
            config.getProperty("checkout.zipcode")
        );
        
        // Continue to overview
        OverviewPage overviewPage = checkoutPage.clickContinue();
        
        // Verify overview page
        Assert.assertTrue(overviewPage.getPageTitle().contains("CHECKOUT: OVERVIEW"), 
            "Should be on checkout overview page");
        
        // Complete purchase
        overviewPage.clickFinish();
        
        // Verify completion
        Assert.assertTrue(overviewPage.isCheckoutComplete(), 
            "Checkout should be completed successfully");
        Assert.assertEquals(overviewPage.getCompleteHeader(), "THANK YOU FOR YOUR ORDER", 
            "Completion message should be displayed");
    }

    @Test(priority = 2, description = "Verify checkout cancelation")
    public void testCheckoutCancelation() {
        // Add a product to cart
        productsPage.addProductToCart("Test.allTheThings() T-Shirt (Red)");
        
        // Go to cart page
        CartPage cartPage = productsPage.clickCartIcon();
        
        // Start checkout
        CheckoutPage checkoutPage = cartPage.clickCheckout();
        
        // Cancel checkout
        CartPage returnedCartPage = checkoutPage.clickCancel();
        
        // Verify we're back on cart page
        Assert.assertTrue(returnedCartPage.getPageTitle().contains("YOUR CART"), 
            "Should return to cart page after canceling checkout");
    }
}