package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    WebDriver driver;
    WebDriverWait wait;
     public BasePage(WebDriver driver)
     {
         this.driver=driver;
         wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     }
     public WebElement waitForElement(By locator)
     {
         return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
     }
     public void test(By locator,String text)
     {
         waitForElement(locator).sendKeys(text);
     }
     public void click(By locator)
     {
         waitForElement(locator).click();
     }
     public String getText(By locator)
     {
         return waitForElement(locator).getText();
     }
}