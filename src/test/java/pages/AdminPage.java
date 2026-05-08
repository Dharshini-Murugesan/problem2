package pages;

import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    By adminMenu = By.xpath("//span[text()='Admin']");
    By addButton = By.xpath("//button[normalize-space()='Add']");
    By userRoleDropdown = By.xpath("(//div[contains(@class,'oxd-select-text')])[1]");
    By essRoleOption = By.xpath("//span[text()='ESS']");
    By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']");
    By usernameField = By.xpath("(//input[contains(@class,'oxd-input')])[2]");
    By statusDropdown = By.xpath("(//div[contains(@class,'oxd-select-text')])[2]");
    By enabledOption = By.xpath("//span[text()='Enabled']");
    By passwordField = By.xpath("(//input[@type='password'])[1]");
    By confirmPasswordField = By.xpath("(//input[@type='password'])[2]");
    By saveButton = By.xpath("//button[@type='submit']");
    By searchUsernameField = By.xpath("(//input[contains(@class,'oxd-input')])[2]");
    By searchButton = By.xpath("//button[@type='submit']");
    By userResult = By.xpath("//div[@role='rowgroup']");
    By deleteButton = By.xpath("//i[@class='oxd-icon bi-trash']");
    By confirmDeleteButton = By.xpath("//button[normalize-space()='Yes, Delete']");
    By noRecordsFound = By.xpath("//span[text()='No Records Found']");

    public AdminPage(WebDriver driver) {
        super(driver);
    }
    public void goToAdminModule() {
        click(adminMenu);
    }
    public void createUser(String employeeName, String username, String password) {
        click(addButton);
        click(userRoleDropdown);
        click(essRoleOption);
        test(employeeNameField, employeeName);
        test(usernameField, username);
        click(statusDropdown);
        click(enabledOption);
        test(passwordField, password);
        test(confirmPasswordField, password);
        click(saveButton);
    }
    public void searchUser(String username) {
        test(searchUsernameField, username);
        click(searchButton);
    }
    public boolean isUserDisplayed() {
        return waitForElement(userResult).isDisplayed();
    }
    public void deleteUser() {
        click(deleteButton);
        click(confirmDeleteButton);
    }
    public boolean isNoRecordFoundDisplayed() {
        return waitForElement(noRecordsFound).isDisplayed();
    }
}