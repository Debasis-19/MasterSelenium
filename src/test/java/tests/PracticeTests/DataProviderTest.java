package tests.PracticeTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DataProviderTest {
    private final ThreadLocal<WebDriver>tdriver = new ThreadLocal<>();
    private final ThreadLocal<WebDriverWait> twait = new ThreadLocal<>();
    WebDriver driver;
    WebDriverWait wait;
    public void setDriver(WebDriver driver){
        tdriver.set(driver);
    }
    public WebDriver getDriver(){
        return tdriver.get();
    }
    public WebDriverWait getWait(){
        return twait.get();
    }
    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        setDriver(driver);
        getDriver().manage().window().maximize();
        wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        twait.set(wait);
        getDriver().get("https://ecommercepracticeportal.netlify.app/");
    }
    @Test(dataProvider = "productData")
    public void searchProductTest(String searchData){
        getDriver().findElement(By.linkText("Shop Now")).click();
        WebElement searchElement = getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Search products...']:nth-child(2)")));
        searchElement.sendKeys(searchData);
        getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".row div.card")));
        List<WebElement> products = getDriver().findElements(By.cssSelector(".row div.card"));
        Assert.assertEquals(products.size(),1);
        String showNoOfProductsText = getDriver().findElement(By.xpath("(//p[@class='text-muted'])[2]")).getText();
        System.out.println(showNoOfProductsText);
        Assert.assertTrue(showNoOfProductsText.contains("1"));
    }
    @AfterMethod
    public void tearDown(){
        if(getDriver()!=null){
            getDriver().quit();
            tdriver.remove();
        }

    }

    @DataProvider(parallel = true)
    public Object[][] productData(){
        return new Object[][]{
                {"Denim Jacket"},{"Floral Summer Dress"}
        };
    }
}
