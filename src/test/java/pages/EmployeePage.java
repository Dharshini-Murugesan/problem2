package pages;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class EmployeePage extends BasePage {

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addEmployeeButton = By.xpath("//a[text()='Add Employee']");

    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveButton = By.xpath("//button[@type='submit']");
    By employeeNameSearch = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
    By searchButton = By.xpath("//button[@type='submit']");
    By employeeResult = By.xpath("//div[@role='rowgroup']");
    By noRecordsFound = By.xpath("//span[text()='No Records Found']");
    public EmployeePage(WebDriver driver) {
        super(driver);
    }
    public void goToPIM() {
        click(pimMenu);
    }

    public void addEmployee(String firstName, String lastName) {
        click(addEmployeeButton);
        test(firstNameField, firstName);
        test(lastNameField, lastName);
        click(saveButton);
    }

    public void searchEmployee(String employeeName) {
        test(employeeNameSearch, employeeName);
        click(searchButton);
    }

    public boolean isEmployeeDisplayed() {
        return waitForElement(employeeResult).isDisplayed();
    }

    public boolean isNoRecordFoundDisplayed() {
        return waitForElement(noRecordsFound).isDisplayed();
    }
}