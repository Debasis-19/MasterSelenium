package tests.AppTests;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegistrationPage;
import tests.BaseTest.TestBase;

public class RegistrationTest extends TestBase {
    HomePage homePage;
    RegistrationPage registrationPage;
    @Test(groups = "Smoke")
    public void registerNewUser(){
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);
        homePage.navigateToRegisterScreen();
        logger.info("Navigated to registration page");
        registrationPage.enterPersonalDetails("Selenium","Automation",getRandomEmail(),"1901912920")
                        .enterPassword("test@1234","test@1234").checkPolicy().clickContinue();
        String actualMessage = registrationPage.getConfirmationMessage();
        if(actualMessage.equalsIgnoreCase("Your Account Has Been Created!")){
            System.out.println("Account created successfully : " + actualMessage);
        }else{
            System.out.println("Account creation failed!!!");
            Assert.fail();
        }
        logger.info("Registration is successful");

    }
    public String getRandomEmail(){
        return RandomStringUtils.randomAlphabetic(8).toLowerCase() + "@test.com";
    }
}
