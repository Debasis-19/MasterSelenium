package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MyAccountPage extends BasePage{
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//h2[text()='My Account']")
    WebElement myAccountText;
    @FindBy(linkText = "Logout")
    WebElement logoutLink;

    public boolean isMyAccountDisplayed(){
        try{
            wait.until(ExpectedConditions.visibilityOf(myAccountText));
            return myAccountText.isDisplayed();
        }catch (Exception e){
            return false;
        }

    }
    public MyAccountPage clickOnLogout(){
        logoutLink.click();
        return this;
    }
}
