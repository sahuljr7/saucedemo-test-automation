package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(className = "cart_button")
    private List<WebElement> removeButtons;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartItemNames;

    @FindBy(className = "removed_cart_item")
    private List<WebElement> removedItems;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public int getCartItemsCount() {
        return cartItems.size();
    }

    public boolean isItemInCart(String itemName) {
        for (WebElement itemNameElement : cartItemNames) {
            if (itemNameElement.getText().equals(itemName)) {
                return true;
            }
        }
        return false;
    }

    public void removeItemFromCart(String itemName) {
        for (int i = 0; i < cartItemNames.size(); i++) {
            if (cartItemNames.get(i).getText().equals(itemName)) {
                // Find the remove button for this specific item
                WebElement removeButton = removeButtons.get(i);
                removeButton.click();
                
                // Wait for the item to be removed
                wait.until(ExpectedConditions.invisibilityOf(cartItems.get(i)));
                break;
            }
        }
    }

    public void removeItemFromCartByIndex(int index) {
        if (index >= 0 && index < removeButtons.size()) {
            removeButtons.get(index).click();
            
            // Wait for removal to complete
            wait.until(ExpectedConditions.numberOfElementsToBe(By.className("cart_item"), 
                     cartItems.size() - 1));
        }
    }

    public void removeAllItemsFromCart() {
        while (!removeButtons.isEmpty()) {
            removeButtons.get(0).click();
            
            // Wait for button to become stale (item removed)
            wait.until(ExpectedConditions.stalenessOf(removeButtons.get(0)));
        }
    }

    public String getCartItemName(int index) {
        if (index >= 0 && index < cartItemNames.size()) {
            return cartItemNames.get(index).getText();
        }
        return null;
    }

    public double getCartItemPrice(int index) {
        if (index >= 0 && index < cartItems.size()) {
            WebElement priceElement = cartItems.get(index).findElement(By.className("inventory_item_price"));
            String priceText = priceElement.getText().replace("$", "");
            return Double.parseDouble(priceText);
        }
        return 0.0;
    }

    public CheckoutPage clickCheckout() {
        checkoutButton.click();
        return new CheckoutPage(driver);
    }

    public ProductsPage clickContinueShopping() {
        continueShoppingButton.click();
        return new ProductsPage(driver);
    }

    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }

    public int getNumberOfRemovedItems() {
        return removedItems.size();
    }

    public void waitForCartToUpdate() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
    }
}