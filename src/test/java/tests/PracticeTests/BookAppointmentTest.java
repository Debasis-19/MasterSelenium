package tests.PracticeTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.Objects;

public class BookAppointmentTest {
    WebDriver driver;
    WebDriverWait wait;
    @Parameters({"baseURL"})
    @BeforeTest
    public void init(@Optional String baseURL){
        if(Objects.isNull(baseURL)){
            baseURL = "https://codenboxautomationlab.com/about/booking/";
        }
        System.out.println(baseURL);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get(baseURL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @Test(enabled = true)
    public void selectBookingDates(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".datepick-header span:nth-child(1)")));
        String bookingMonth = driver.findElement(By.cssSelector(".datepick-header span:nth-child(1)")).getText();
        String bookingYear = driver.findElement(By.cssSelector(".datepick-header span:nth-child(2)")).getText();
        System.out.println("Booking Month : " +bookingMonth);
        System.out.println("Booking Year : " +bookingYear);
        //select a future month
        while(!(bookingMonth.equals("October") && bookingYear.equals("2025"))){
            driver.findElement(By.cssSelector(".datepick-next a")).click();
            bookingMonth = driver.findElement(By.cssSelector(".datepick-header span:nth-child(1)")).getText();
            bookingYear = driver.findElement(By.cssSelector(".datepick-header span:nth-child(2)")).getText();
        }
        driver.findElement(By.xpath("//a[normalize-space()='9']")).click();

    }
    @Test(dependsOnMethods = "selectBookingDates")
    public void submitBookingAppointment(){
        WebElement timeSlots = driver.findElement(By.id("rangetime1"));
        Select select = new Select(timeSlots);
        select.selectByValue("15:00 - 16:00");
        driver.findElement(By.id("name1")).sendKeys("Booking");
        driver.findElement(By.cssSelector("#secondname1")).sendKeys("Appointment");
        driver.findElement(By.id("email1")).sendKeys("automation@gmail.com");
        driver.findElement(By.id("details1")).sendKeys("Medical Booking");
        driver.findElement(By.xpath("//button[text()='Send']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".wpbc_ty__message ")));
        String bookingConfirmationText = driver.findElement(By.cssSelector(".wpbc_ty__message ")).getText();
        System.out.println("Booking confirmed Text is : " + bookingConfirmationText);
    }
    @AfterTest
    public void tearDown(){
        driver.quit();
    }
}
