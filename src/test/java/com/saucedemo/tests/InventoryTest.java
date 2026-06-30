package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class InventoryTest extends BaseTest {

    private InventoryPage loginAndGetInventoryPage() {
        return new LoginPage()
            .open()
            .loginWith(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());
    }

    // TC007
    @Test(description = "Inventory page displays 6 products")
    public void testInventoryPageDisplaysProducts() {
        InventoryPage page = loginAndGetInventoryPage();
        Assert.assertEquals(page.getItemCount(), 6, "Should display exactly 6 products");
    }

    // TC008
    @Test(description = "Add single item to cart updates cart badge")
    public void testAddItemToCart() {
        InventoryPage page = loginAndGetInventoryPage();
        page.addItemToCartByIndex(0);
        Assert.assertEquals(page.getCartBadgeCount(), "1", "Cart badge should show 1");
    }

    // TC009
    @Test(description = "Add multiple items updates cart badge count")
    public void testAddMultipleItemsToCart() {
        InventoryPage page = loginAndGetInventoryPage();
        page.addItemToCartByIndex(0)
            .addItemToCartByIndex(1)
            .addItemToCartByIndex(2);
        Assert.assertEquals(page.getCartBadgeCount(), "3", "Cart badge should show 3");
    }

    // TC010
    @Test(description = "Sort products by price low to high")
    public void testSortByPriceLowToHigh() {
        InventoryPage page = loginAndGetInventoryPage();
        page.sortBy("lohi");
        List<Double> prices = page.getItemPricesList();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                "Prices should be in ascending order");
        }
    }

    // TC011
    @Test(description = "Sort products by name A to Z")
    public void testSortByNameAToZ() {
        InventoryPage page = loginAndGetInventoryPage();
        page.sortBy("az");
        List<String> names = page.getItemNamesList();
        for (int i = 0; i < names.size() - 1; i++) {
            Assert.assertTrue(names.get(i).compareToIgnoreCase(names.get(i + 1)) <= 0,
                "Names should be in A-Z order");
        }
    }

    // TC012
    @Test(description = "User can logout from inventory page")
    public void testLogout() {
        InventoryPage page = loginAndGetInventoryPage();
        LoginPage loginPage = page.logout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "Should redirect to login page after logout");
    }
}
