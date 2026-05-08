package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
public class LoginTest extends BaseTest {
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"Admin", "admin123", "success"},
                {"Admin", "wrongpassword", "invalid"},
                {"", "", "required"}
        };
    }
    @Test(dataProvider = "loginData")
    public void loginTest(
            String username,
            String password,
            String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        if (expectedResult.equals("success")) {
            DashboardPage dashboardPage = new DashboardPage(driver);
            Assert.assertTrue(dashboardPage.isDashboardDisplayed());
        }
        else if (expectedResult.equals("invalid")) {
            Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
        }
        else if (expectedResult.equals("required")) {
            Assert.assertEquals(loginPage.getRequiredMessage(), "Required");
        }
    }
    @Test
    public void logoutTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}