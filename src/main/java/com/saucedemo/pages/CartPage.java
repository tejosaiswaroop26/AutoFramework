package com.saucedemo.pages;

import com.saucedemo.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> cartItemNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> cartItemPrices;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(css = ".title")
    private WebElement pageTitle;

    public boolean isOnCartPage() {
        return driver.getCurrentUrl().contains("cart");
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public List<String> getCartItemNames() {
        return cartItemNames.stream().map(WebElement::getText).toList();
    }

    public CartPage removeItemByIndex(int index) {
        List<WebElement> removeButtons = driver.findElements(
            org.openqa.selenium.By.cssSelector(".cart_button"));
        click(removeButtons.get(index));
        return this;
    }

    public CheckoutPage proceedToCheckout() {
        click(checkoutButton);
        return new CheckoutPage();
    }

    public InventoryPage continueShopping() {
        click(continueShoppingButton);
        return new InventoryPage();
    }

    public boolean isItemInCart(String itemName) {
        return cartItemNames.stream().anyMatch(e -> e.getText().equals(itemName));
    }
}
