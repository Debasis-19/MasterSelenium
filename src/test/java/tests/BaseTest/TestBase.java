package tests.BaseTest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.*;
import utils.ConfigReader;


public class TestBase {
    protected Logger logger = LogManager.getLogger(TestBase.class);
    protected WebDriver driver;
    ChromeOptions chromeOptions;
    FirefoxOptions firefoxOptions;
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browserName"})
    public void setUp(@Optional String browserName){
        //String browser = browserName!=null? browserName : "Firefox";
        String browser = browserName!=null? browserName : ConfigReader.readProperties().getProperty("browser");
        switch (browser){
            case "Chrome" -> {
                chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                driver = new ChromeDriver(chromeOptions);
            }
            case "Firefox" -> {
                driver = new FirefoxDriver();
                driver.manage().window().maximize();
            }
            case "ChromeHeadless" -> {
                chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--headless");
                driver = new ChromeDriver(chromeOptions);
            }
            case "FirefoxHeadless" -> {
                firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--headless");
                driver = new FirefoxDriver(firefoxOptions);
            }
            default -> {
                System.out.println("No specified browser name found : " + browserName);
            }
        }
        driver.get(ConfigReader.readProperties().getProperty("baseURL"));
        logger.info("App url is launched");
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        driver.quit();
    }
}
