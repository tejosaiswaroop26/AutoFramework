package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    private CheckoutPage navigateToCheckout() {
        return new LoginPage()
            .open()
            .loginWith(ConfigReader.getValidUsername(), ConfigReader.getValidPassword())
            .addItemToCartByIndex(0)
            .goToCart()
            .proceedToCheckout();
    }

    // TC017
    @Test(description = "Complete checkout with valid information")
    public void testSuccessfulCheckout() {
        CheckoutPage checkoutPage = navigateToCheckout()
            .fillCustomerInfo("John", "Doe", "12345")
            .clickContinue()
            .finishOrder();

        Assert.assertTrue(checkoutPage.isOrderConfirmed(),
            "Order confirmation header should be displayed");
        Assert.assertEquals(checkoutPage.getConfirmationHeader(), "Thank you for your order!");
    }

    // TC018
    @Test(description = "Checkout overview displays price summary")
    public void testCheckoutOverviewHasPriceSummary() {
        CheckoutPage checkoutPage = navigateToCheckout()
            .fillCustomerInfo("Jane", "Smith", "67890")
            .clickContinue();

        Assert.assertFalse(checkoutPage.getSubtotal().isEmpty(), "Subtotal should be shown");
        Assert.assertFalse(checkoutPage.getTax().isEmpty(), "Tax should be shown");
        Assert.assertFalse(checkoutPage.getTotal().isEmpty(), "Total should be shown");
    }

    // TC019
    @Test(description = "Missing first name shows validation error")
    public void testCheckoutMissingFirstName() {
        CheckoutPage checkoutPage = navigateToCheckout()
            .fillCustomerInfo("", "Doe", "12345")
            .clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
            "Error should be shown when first name is missing");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"));
    }

    // TC020
    @Test(description = "Missing postal code shows validation error")
    public void testCheckoutMissingPostalCode() {
        CheckoutPage checkoutPage = navigateToCheckout()
            .fillCustomerInfo("John", "Doe", "")
            .clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
            "Error should be shown when postal code is missing");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"));
    }
}
