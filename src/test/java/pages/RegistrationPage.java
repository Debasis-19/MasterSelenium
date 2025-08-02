package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver){
        super(driver);
    }
    @FindBy(id = "input-firstname")
    WebElement firstNameInput;
    @FindBy(id = "input-lastname")
    WebElement lastNameInput;
    @FindBy(id = "input-email")
    WebElement emailInput;
    @FindBy(id = "input-telephone")
    WebElement phoneInput;
    @FindBy(id = "input-password")
    WebElement passwordInput;
    @FindBy(id = "input-confirm")
    WebElement confirmPasswordInput;
    @FindBy(css = "input[name='agree']")
    WebElement agreeChkbox;
    @FindBy(css = "input[value='Continue']")
    WebElement continueBtn;
    @FindBy(css = "#content h1")
    WebElement accountCreationMessage;

    public RegistrationPage enterPersonalDetails(String firstName,String lastName,String email,String phone){
        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        emailInput.sendKeys(email);
        phoneInput.sendKeys(phone);
        return this;
    }
    public RegistrationPage enterPassword(String password,String confirmPass){
        passwordInput.sendKeys(password);
        confirmPasswordInput.sendKeys(confirmPass);
        return this;
    }
    public RegistrationPage checkPolicy(){
        agreeChkbox.click();
        return this;
    }
    public void clickContinue(){
        continueBtn.click();
    }
    public String getConfirmationMessage(){
        wait.until(ExpectedConditions.visibilityOf(accountCreationMessage));
        return accountCreationMessage.getText();
    }

}
