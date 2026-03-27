package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class DWSLoginDDT
{public static WebDriver driver=null;

	@Test
 public void login() throws IOException, InterruptedException
 {
	Properties prop =new Properties();
	FileInputStream fis =new FileInputStream(".\\\\src\\\\test\\\\resources\\\\configuration.properties");
	prop.load(fis);
	String un=prop.getProperty("username");
	String pw=prop.getProperty("password");
	String url=prop.getProperty("url");
	String browser=prop.getProperty("browser");
	if(browser.equals("chrome"))
	{
		driver=new ChromeDriver();
	}
	else if(browser.equals("edge"))
	{
		driver=new EdgeDriver();
	}
	else if(browser.equals("firefox"))
	{
		driver=new FirefoxDriver();
	}
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.get(url);
     driver.findElement(By.className("ico-login")).click();
     driver.findElement(By.id("Email")).sendKeys(un);
     driver.findElement(By.name("Password")).sendKeys(pw);
     driver.findElement(By.cssSelector(".button-1.login-button")).click();
     Thread.sleep(1000);
     driver.close();
	 
 }
}
