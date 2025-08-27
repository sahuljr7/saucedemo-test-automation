package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private ConfigReader config = new ConfigReader();

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        
        ProductsPage productsPage = loginPage.login(
            config.getProperty("valid.username"), 
            config.getProperty("valid.password")
        );
        
        Assert.assertTrue(productsPage.isProductPageDisplayed(), 
            "Products page should be displayed after successful login");
    }

    @Test(priority = 2, description = "Verify login fails with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.enterUsername(config.getProperty("invalid.username"));
        loginPage.enterPassword(config.getProperty("invalid.password"));
        loginPage.clickLogin();
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Username and password do not match"), 
            "Error message should indicate invalid credentials");
    }

    @Test(priority = 3, description = "Verify login fails with empty credentials")
    public void testLoginWithEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Username is required"), 
            "Error message should indicate username is required");
    }
}