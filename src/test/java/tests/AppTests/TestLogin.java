package tests.AppTests;

import listeners.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPagePF;
import pages.MyAccountPage;
import tests.BaseTest.TestBase;
import utils.ConfigReader;

public class TestLogin extends TestBase {
    HomePage homePage;
    LoginPagePF logingPage;
    MyAccountPage accountPage;
    @Test(groups = "Sanity",retryAnalyzer = RetryAnalyzer.class)
    public void loginToApp(){
        homePage = new HomePage(driver);
        logingPage = new LoginPagePF(driver);
        accountPage = new MyAccountPage(driver);
        homePage.navigateToLoginScreen();
        logingPage.loginToApp(ConfigReader.getEmail(),ConfigReader.getPassword());
        Assert.assertTrue(accountPage.isMyAccountDisplayed());
        accountPage.clickOnLogout();
    }
}
