package baseClass;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase1  extends DwsLogin{
@Test
public void tc_() throws InterruptedException
{
	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	
}
}
