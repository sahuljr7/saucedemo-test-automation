package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {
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

    @Test(priority = 1, description = "Verify products page is displayed after login")
    public void testProductsPageDisplayed() {
        Assert.assertTrue(productsPage.isProductPageDisplayed(), 
            "Products page should be displayed after login");
    }

    @Test(priority = 2, description = "Verify products are displayed on the page")
    public void testProductsAreDisplayed() {
        int productCount = productsPage.getInventoryItemsCount();
        Assert.assertTrue(productCount > 0, "There should be products displayed on the page");
    }

    @Test(priority = 3, description = "Verify products can be sorted by name")
    public void testSortProductsByName() {
        productsPage.sortProducts("Name (A to Z)");
        // Additional verification can be added to check the actual sorting
    }

    @Test(priority = 4, description = "Verify products can be sorted by price")
    public void testSortProductsByPrice() {
        productsPage.sortProducts("Price (low to high)");
        // Additional verification can be added to check the actual sorting
    }

    @Test(priority = 5, description = "Verify user can logout")
    public void testLogout() {
        productsPage.logout();
        
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), 
            "Login page should be displayed after logout");
    }
}