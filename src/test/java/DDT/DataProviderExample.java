package DDT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample
{
	@DataProvider (name="dwsLogin")
public Object[][] sender()
{
		Object[][]obj=new Object[3][2];
		obj[0][0]="admin01@gmail.com";
		obj[0][1]="admin01";
		obj[1][0]="admin02@gmail.com";
		obj[1][1]="admin02";
		obj[2][0]="admin03@gmail.com";
		obj[2][1]="admin03";

	return obj;
}
	@Test(dataProvider ="dwsLogin")
	public void receiver(String un,String pw) throws InterruptedException 
	{
		    WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        Thread.sleep(1000);
	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.className("ico-login")).click();
	        driver.findElement(By.id("Email")).sendKeys(un);
	        driver.findElement(By.name("Password")).sendKeys(pw);
	        driver.findElement(By.cssSelector(".button-1.login-button")).click();
	        Thread.sleep(1000);
	        driver.close();
	        
	}
}
