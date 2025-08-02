package tests.PracticeTests;

import listeners.RetryAnalyzer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class TestRetry {
    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void searchProductTest(){
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://ecommercepracticeportal.netlify.app/");
        driver.findElement(By.linkText("Shop Now")).click();
        WebElement searchElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Search products...']:nth-child(2)")));
        searchElement.sendKeys("Floral Summer Dress");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".row div.card")));
        List<WebElement> products = driver.findElements(By.cssSelector(".row div.card"));
        try {
            Assert.assertEquals(products.size(),2);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }finally {
            driver.quit();
        }

        String showNoOfProductsText = driver.findElement(By.xpath("(//p[@class='text-muted'])[2]")).getText();
        System.out.println(showNoOfProductsText);
        Assert.assertTrue(showNoOfProductsText.contains("1"));
    }
}
