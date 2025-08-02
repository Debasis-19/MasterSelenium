package tests.AppTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPagePF;
import tests.BaseTest.TestBase;

import java.util.List;

public class LoginTestPF{
    WebDriver driver;
    LoginPagePF loginPage;
    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
    }

    @Test
    public void appLoginTest(){
        loginPage = new LoginPagePF(driver);
        loginPage.loginToApp("testautomation11@gmail.com","test@1234");
    }
    @Test
    public void invalidLoginTest(){
        loginPage = new LoginPagePF(driver);
        loginPage.loginToApp("testautomation11@gmail.com","test@123");
        String errorMsg = loginPage.getErrorMessage();
        System.out.println("Displayed warning message is : " + errorMsg);
        Assert.assertEquals(errorMsg,"Warning: No match for E-Mail Address and/or Password.");
    }
    @Test
    public void getTotalLinksOnLoginPage(){
        loginPage = new LoginPagePF(driver);
        List<WebElement> links = loginPage.getAllLinks();
        System.out.println("No of links size is : " + links.size());
    }
    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
