package task1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseClass {

    public WebDriver driver;
    //WebDriver driver = new ChromeDriver();

    @BeforeClass
    public void openBrowser() {
    	System.setProperty("webdriver.chrome.driver",
    			"C:\\Users\\Aditi\\Downloads\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
    }

    @BeforeMethod
    public void login() {
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @AfterMethod
    public void logout() {
        driver.findElement(By.linkText("Log out")).click();
    }

    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}
