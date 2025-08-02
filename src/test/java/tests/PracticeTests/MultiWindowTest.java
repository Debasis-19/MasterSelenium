package tests.PracticeTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class MultiWindowTest {
    WebDriver driver;
    WebDriverWait wait;
    @BeforeMethod
    @Parameters("appURL")
    public void init(@Optional String appURL){
        if(Objects.isNull(appURL)){
            appURL = "https://codenboxautomationlab.com/practice/";
        }
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get(appURL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @Test(enabled = true)
    public void multiWindowHandleTest() {
        String parentWindowId = driver.getWindowHandle();
        System.out.println("Parent Window ID : " + parentWindowId);
        driver.findElement(By.id("openwindow")).click();
        Set<String> allWindowIds = driver.getWindowHandles();
        for (String windowID : allWindowIds){
            if(!parentWindowId.equals(windowID)){
                driver.switchTo().window(windowID);
                wait.until(ExpectedConditions.titleContains("Solution"));
                System.out.println("Child window title is : " + driver.getTitle());
                driver.manage().window().maximize();
                List<WebElement> links = driver.findElements(By.cssSelector("#menu-menu-landing span.ct-menu-item"));
                links.forEach(element -> System.out.println(element.getText()));
            }
        }
        driver.switchTo().window(parentWindowId);
        System.out.println("Parent window title : " + driver.getTitle());
        driver.quit();
    }
}
