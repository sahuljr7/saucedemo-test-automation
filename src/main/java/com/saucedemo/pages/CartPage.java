package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage {
    private WebDriver driver;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public int getCartItemsCount() {
        return cartItems.size();
    }

    public boolean isItemInCart(String itemName) {
        for (WebElement item : cartItems) {
            if (item.findElement(By.className("inventory_item_name")).getText().equals(itemName)) {
                return true;
            }
        }
        return false;
    }

    public void removeItemFromCart(String itemName) {
        for (WebElement item : cartItems) {
            if (item.findElement(By.className("inventory_item_name")).getText().equals(itemName)) {
                item.findElement(By.tagName("button")).click();
                break;
            }
        }
    }

    public CheckoutPage clickCheckout() {
        checkoutButton.click();
        return new CheckoutPage(driver);
    }

    public ProductsPage clickContinueShopping() {
        continueShoppingButton.click();
        return new ProductsPage(driver);
    }
}