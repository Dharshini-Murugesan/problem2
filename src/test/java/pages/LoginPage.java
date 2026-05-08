// LoginPage.java

package pages;

import base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    By usernameField = By.name("username");
    By passwordField = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");
    By errorMessage = By.xpath("//p[contains(@class,'alert-content-text')]");
    By requiredMessage = By.xpath("//span[text()='Required']");
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void login(String username, String password) {
        test(usernameField, username);
        test(passwordField, password);
        click(loginButton);
    }
    public String getErrorMessage() {
        return getText(errorMessage);
    }
    public String getRequiredMessage() {
        return getText(requiredMessage);
    }
}