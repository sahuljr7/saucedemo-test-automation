package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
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

    @Test(priority = 1, description = "Verify adding product to cart")
    public void testAddProductToCart() {
        // Add a product to cart
        productsPage.addProductToCart("Sauce Labs Backpack");
        
        // Go to cart page
        CartPage cartPage = productsPage.clickCartIcon();
        
        // Verify product is in cart
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"), 
            "Product should be in the cart");
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, 
            "There should be 1 item in the cart");
    }

    @Test(priority = 2, description = "Verify removing product from cart")
    public void testRemoveProductFromCart() {
        // Add a product to cart
        productsPage.addProductToCart("Sauce Labs Bike Light");
        
        // Go to cart page
        CartPage cartPage = productsPage.clickCartIcon();
        
        // Verify product is in cart
        Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Bike Light"), 
            "Product should be in the cart");
        
        // Remove product from cart
        cartPage.removeItemFromCart("Sauce Labs Bike Light");
        
        // Verify cart is empty
        Assert.assertEquals(cartPage.getCartItemsCount(), 0, 
            "Cart should be empty after removing the item");
    }

    @Test(priority = 3, description = "Verify continue shopping functionality")
    public void testContinueShopping() {
        // Go to cart page
        CartPage cartPage = productsPage.clickCartIcon();
        
        // Click continue shopping
        ProductsPage returnedProductsPage = cartPage.clickContinueShopping();
        
        // Verify we're back on products page
        Assert.assertTrue(returnedProductsPage.isProductPageDisplayed(), 
            "Should return to products page after clicking continue shopping");
    }
}