// DashboardPage.java

package pages;

import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    By profileMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By logoutButton = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    public boolean isDashboardDisplayed() {
        return waitForElement(dashboardHeader).isDisplayed();
    }
    public void logout() {
        click(profileMenu);
        click(logoutButton);
    }
}