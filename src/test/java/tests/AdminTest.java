package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.AdminPage;
import pages.LoginPage;

public class AdminTest extends BaseTest {

    AdminPage adminPage;
    String username = "testuser123";
    String password = "Test@12345";

    @BeforeMethod
    public void adminSetup() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        adminPage = new AdminPage(driver);
        adminPage.goToAdminModule();
    }
    @Test(priority = 1)
    public void createSystemUserTest() {

        adminPage.createUser("Paul Collings", username, password);
        Assert.assertTrue(adminPage.isUserDisplayed());
    }
    @Test(priority = 2)
    public void verifyUserInListTest() {
        adminPage.searchUser(username);
        Assert.assertTrue(adminPage.isUserDisplayed());
    }
    @Test(priority = 3)
    public void deleteUserTest() {
        adminPage.searchUser(username);
        adminPage.deleteUser();
        adminPage.searchUser(username);
        Assert.assertTrue(adminPage.isNoRecordFoundDisplayed());
    }
}