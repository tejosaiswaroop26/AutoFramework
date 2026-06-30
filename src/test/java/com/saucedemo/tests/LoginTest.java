package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // TC001
    @Test(description = "Valid user can login successfully")
    public void testSuccessfulLogin() {
        InventoryPage inventoryPage = new LoginPage()
            .open()
            .loginWith(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());

        Assert.assertTrue(inventoryPage.isOnInventoryPage(), "Should navigate to inventory page after login");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
    }

    // TC002
    @Test(description = "Login page loads with all elements")
    public void testLoginPageLoads() {
        LoginPage loginPage = new LoginPage().open();
        Assert.assertTrue(loginPage.isOnLoginPage(), "Login button should be visible");
        Assert.assertTrue(loginPage.isLogoDisplayed(), "Swag Labs logo should be visible");
    }

    // TC003
    @Test(description = "Invalid credentials show error message")
    public void testInvalidCredentials() {
        LoginPage loginPage = new LoginPage()
            .open()
            .loginWithInvalidCredentials("wrong_user", "wrong_pass");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
    }

    // TC004
    @Test(description = "Locked out user cannot login")
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage()
            .open()
            .loginWithInvalidCredentials(ConfigReader.getLockedUsername(), ConfigReader.getValidPassword());

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should be shown for locked user");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

    // TC005
    @Test(description = "Empty username shows error")
    public void testEmptyUsername() {
        LoginPage loginPage = new LoginPage()
            .open()
            .loginWithInvalidCredentials("", ConfigReader.getValidPassword());

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should appear for empty username");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"));
    }

    // TC006
    @Test(description = "Empty password shows error")
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage()
            .open()
            .loginWithInvalidCredentials(ConfigReader.getValidUsername(), "");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should appear for empty password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"));
    }
}
