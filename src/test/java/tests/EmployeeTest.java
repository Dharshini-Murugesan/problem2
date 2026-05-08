package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.EmployeePage;
import pages.LoginPage;
public class EmployeeTest extends BaseTest {
    EmployeePage employeePage;

    @BeforeMethod
    public void employeeSetup() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        employeePage = new EmployeePage(driver);
        employeePage.goToPIM();
    }
    @Test
    public void addEmployeeTest() {
        employeePage.addEmployee("Dharshini", "Murugesan");
        Assert.assertTrue(employeePage.isEmployeeDisplayed());
    }
    @Test
    public void searchEmployeeTest() {
        employeePage.searchEmployee("Dharshini");
        Assert.assertTrue(employeePage.isEmployeeDisplayed());
    }
    @Test
    public void openEmployeeRecordTest() {
        employeePage.searchEmployee("Dharshini");
        Assert.assertTrue(employeePage.isEmployeeDisplayed());
    }
    @Test
    public void invalidEmployeeSearchTest() {
        employeePage.searchEmployee("XYZINVALID");
        Assert.assertTrue(employeePage.isNoRecordFoundDisplayed());
    }
}