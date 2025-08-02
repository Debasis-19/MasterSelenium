package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LoginPagePF {
    WebDriver driver;
    public LoginPagePF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(id = "input-email")
    WebElement emailId;
    @FindBy(id = "input-password")
    WebElement passwordID;
    @FindBy(css = "input[value='Login']")
    WebElement loginBtn;
    @FindBy(css = ".alert")
    WebElement errorMessage;
    @FindBy(tagName = "a")
    List<WebElement> allLinks;

    public void loginToApp(String email,String password){
        emailId.sendKeys(email);
        passwordID.sendKeys(password);
        loginBtn.click();
    }
    public String getErrorMessage(){
        return errorMessage.getText();
    }
    public List<WebElement> getAllLinks(){
        return allLinks;
    }
}
