package DDT;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAndDDT
{
	@DataProvider (name="dwsLogin")
public Object[][] sender() throws EncryptedDocumentException, IOException
{
		Object[][]obj=new Object[3][2];
		FileInputStream fis=new FileInputStream("C:\\Users\\ADITI\\Documents\\DwsLogin.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[2][0]=sh.getRow(2).getCell(0).toString();
		obj[0][1]=sh.getRow(0).getCell(1).toString();
		obj[1][1]=sh.getRow(1).getCell(1).toString();
		obj[2][1]=sh.getRow(2).getCell(1).toString();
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
	        Thread.sleep(1000);
	        driver.findElement(By.name("Password")).sendKeys(pw);
	        driver.findElement(By.cssSelector(".button-1.login-button")).click();
	        Thread.sleep(1000);
	        driver.close();
	        
	}
}
