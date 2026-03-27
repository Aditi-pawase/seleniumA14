package baseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class DwsLogin {
	public static  WebDriver driver =null;
	@BeforeClass
	public static void preCondition() throws InterruptedException {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.get("https://demowebshop.tricentis.com/");
        
	}
	@BeforeMethod
	public static void login() {
		
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("aditi22@gmail.com");
        driver.findElement(By.name("Password")).sendKeys("Aditi22");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	@AfterMethod
	public static void logout()
	{
		driver.findElement(By.linkText("Log out")).click();
	}
	@AfterClass
	public static void postCondition() 
	{
        driver.quit();

	}
}
