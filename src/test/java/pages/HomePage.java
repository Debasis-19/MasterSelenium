package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    public HomePage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }
    //locators
    @FindBy(linkText = "My Account")
    WebElement myAccountLink;
    @FindBy(linkText = "Register")
    WebElement registerLink;
    @FindBy(linkText = "Login")
    WebElement loginLink;
    //Actions
    public void navigateToRegisterScreen(){
        wait.until(ExpectedConditions.elementToBeClickable(myAccountLink));
        myAccountLink.click();
        WebElement register = wait.until(ExpectedConditions.elementToBeClickable(registerLink));
        register.click();
    }
    public void navigateToLoginScreen(){
        wait.until(ExpectedConditions.elementToBeClickable(myAccountLink));
        myAccountLink.click();
        wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        loginLink.click();
    }
}
