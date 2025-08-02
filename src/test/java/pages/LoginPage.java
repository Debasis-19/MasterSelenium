package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }
    private final By emailId = By.id("input-email");
    private final By passwordID = By.id("input-password");
    private final By loginBtn = By.cssSelector("input[value='Login']");
    private final By errorMessage = By.cssSelector(".alert");
    private final By allLinks = By.tagName("a");

    public void loginToApp(String email,String password){
        driver.findElement(emailId).sendKeys(email);
        driver.findElement(passwordID).sendKeys(password);
        driver.findElement(loginBtn).click();
    }
    public String getErrorMessage(){
        return driver.findElement(errorMessage).getText();
    }
    public List<WebElement> getAllLinks(){
        return driver.findElements(allLinks);
    }
}
