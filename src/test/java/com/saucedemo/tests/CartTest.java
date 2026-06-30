package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private InventoryPage loginAndGetInventoryPage() {
        return new LoginPage()
            .open()
            .loginWith(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());
    }

    // TC013
    @Test(description = "Added item appears in cart with correct name")
    public void testItemAppearsInCart() {
        String targetItem = "Sauce Labs Backpack";
        CartPage cartPage = loginAndGetInventoryPage()
            .addItemToCartByName(targetItem)
            .goToCart();

        Assert.assertTrue(cartPage.isItemInCart(targetItem),
            "'" + targetItem + "' should appear in cart");
    }

    // TC014
    @Test(description = "Cart shows correct item count")
    public void testCartItemCount() {
        CartPage cartPage = loginAndGetInventoryPage()
            .addItemToCartByIndex(0)
            .addItemToCartByIndex(1)
            .goToCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 2,
            "Cart should contain exactly 2 items");
    }

    // TC015
    @Test(description = "Remove item from cart decreases count")
    public void testRemoveItemFromCart() {
        CartPage cartPage = loginAndGetInventoryPage()
            .addItemToCartByIndex(0)
            .addItemToCartByIndex(1)
            .goToCart();

        cartPage.removeItemByIndex(0);
        Assert.assertEquals(cartPage.getCartItemCount(), 1,
            "Cart should contain 1 item after removal");
    }

    // TC016
    @Test(description = "Continue shopping returns to inventory page")
    public void testContinueShopping() {
        CartPage cartPage = loginAndGetInventoryPage()
            .addItemToCartByIndex(0)
            .goToCart();

        InventoryPage inventoryPage = cartPage.continueShopping();
        Assert.assertTrue(inventoryPage.isOnInventoryPage(),
            "Should return to inventory page");
    }
}
