package pages;

import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LeavePage extends BasePage {

    By leaveMenu = By.xpath("//span[text()='Leave']");
    By applyTab = By.xpath("//a[text()='Apply']");
    By leaveTypeDropdown = By.xpath("//div[contains(@class,'oxd-select-text')]");
    By leaveOption = By.xpath("//span[text()='CAN - FMLA']");
    By fromDate = By.xpath("(//input[contains(@class,'oxd-input')])[2]");
    By toDate = By.xpath("(//input[contains(@class,'oxd-input')])[3]");
    By applyButton = By.xpath("//button[@type='submit']");
    By successMessage = By.xpath("//p[contains(text(),'Success')]");
    By myLeaveTab = By.xpath("//a[text()='My Leave']");
    By leaveStatus = By.xpath("//div[@class='oxd-table-body']");
    By errorMessage = By.xpath("//span[contains(text(),'Should')]");
    public LeavePage(WebDriver driver) {
        super(driver);
    }

    public void goToLeaveModule() {
        click(leaveMenu);
    }

    public boolean isLeavePageDisplayed() {
        return waitForElement(applyTab).isDisplayed();
    }

    public void applyLeave(String startDate, String endDate) {
        click(applyTab);
        click(leaveTypeDropdown);
        click(leaveOption);
        click(fromDate);
        test(fromDate, startDate);
        click(toDate);
        test(toDate, endDate);
        click(applyButton);
    }
    public boolean isLeaveApplied() {
        return waitForElement(successMessage).isDisplayed();
    }
    public void openMyLeave() {
        click(myLeaveTab);
    }
    public boolean isLeaveStatusDisplayed() {
        return waitForElement(leaveStatus).isDisplayed();
    }
    public boolean isErrorDisplayed() {
        return waitForElement(errorMessage).isDisplayed();
    }
}