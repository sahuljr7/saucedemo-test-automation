package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPage {
    private WebDriver driver;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public int getInventoryItemsCount() {
        return inventoryItems.size();
    }

    public void addProductToCart(String productName) {
        for (WebElement item : inventoryItems) {
            WebElement itemNameElement = item.findElement(By.className("inventory_item_name"));
            if (itemNameElement.getText().equals(productName)) {
                WebElement addButton = item.findElement(By.tagName("button"));
                addButton.click();
                break;
            }
        }
    }

    public void addProductToCartByIndex(int index) {
        if (index >= 0 && index < inventoryItems.size()) {
            WebElement addButton = inventoryItems.get(index).findElement(By.tagName("button"));
            addButton.click();
        }
    }

    public CartPage clickCartIcon() {
        cartIcon.click();
        return new CartPage(driver);
    }

    public void sortProducts(String sortOption) {
        Select dropdown = new Select(sortDropdown);
        dropdown.selectByVisibleText(sortOption);
    }

    public void logout() {
        menuButton.click();
        try {
            Thread.sleep(500); // Wait for menu to animate
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        logoutLink.click();
    }

    public boolean isProductPageDisplayed() {
        return pageTitle.isDisplayed() && pageTitle.getText().equals("Products");
    }

    public String getProductName(int index) {
        if (index >= 0 && index < inventoryItems.size()) {
            return inventoryItems.get(index).findElement(By.className("inventory_item_name")).getText();
        }
        return null;
    }

    public double getProductPrice(int index) {
        if (index >= 0 && index < inventoryItems.size()) {
            String priceText = inventoryItems.get(index).findElement(By.className("inventory_item_price"))
                    .getText().replace("$", "");
            return Double.parseDouble(priceText);
        }
        return 0.0;
    }
}