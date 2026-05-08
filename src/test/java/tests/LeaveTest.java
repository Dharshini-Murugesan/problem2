package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LeavePage;
import pages.LoginPage;

public class LeaveTest extends BaseTest {
    LeavePage leavePage;
    @BeforeMethod
    public void leaveSetup() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        leavePage = new LeavePage(driver);
        leavePage.goToLeaveModule();
    }
    @Test
    public void navigateLeaveModuleTest() {
        Assert.assertTrue(leavePage.isLeavePageDisplayed());
    }
    @Test
    public void applyLeaveTest() {
        leavePage.applyLeave("2026-15-05", "2026-16-05");
        Assert.assertTrue(leavePage.isLeaveApplied());
    }
    @Test
    public void verifyLeaveListTest() {
        leavePage.openMyLeave();
        Assert.assertTrue(leavePage.isLeaveStatusDisplayed());
    }
    @Test
    public void applyPastDateLeaveTest() {
        leavePage.applyLeave("2024-10-01", "2024-10-02");
        Assert.assertTrue(leavePage.isErrorDisplayed());
    }
}