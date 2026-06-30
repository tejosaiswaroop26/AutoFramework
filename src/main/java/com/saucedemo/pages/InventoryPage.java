package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class InventoryPage extends BasePage {

    @FindBy(css = ".inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> itemNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> itemPrices;

    @FindBy(css = "[data-test='product_sort_container']")
    private WebElement sortDropdown;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement hamburgerMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(css = ".title")
    private WebElement pageTitle;

    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory");
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getItemCount() {
        return inventoryItems.size();
    }

    public InventoryPage addItemToCartByIndex(int index) {
        List<WebElement> addButtons = driver.findElements(
            org.openqa.selenium.By.cssSelector(".btn_inventory"));
        click(addButtons.get(index));
        return this;
    }

    public InventoryPage addItemToCartByName(String itemName) {
        for (int i = 0; i < itemNames.size(); i++) {
            if (itemNames.get(i).getText().equals(itemName)) {
                addItemToCartByIndex(i);
                return this;
            }
        }
        throw new RuntimeException("Item not found: " + itemName);
    }

    public String getCartBadgeCount() {
        return isDisplayed(cartBadge) ? cartBadge.getText() : "0";
    }

    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage();
    }

    public InventoryPage sortBy(String value) {
        new org.openqa.selenium.support.ui.Select(sortDropdown).selectByValue(value);
        return this;
    }

    public List<String> getItemNamesList() {
        return itemNames.stream().map(WebElement::getText).toList();
    }

    public List<Double> getItemPricesList() {
        return itemPrices.stream()
            .map(e -> Double.parseDouble(e.getText().replace("$", "")))
            .toList();
    }

    public LoginPage logout() {
        click(hamburgerMenu);
        click(logoutLink);
        return new LoginPage();
    }
}
