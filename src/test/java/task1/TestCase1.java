package task1;

import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCase1 extends BaseClass {

@Test
public void addGiftCard() {

String url = driver.getCurrentUrl();
Assert.assertTrue(url.contains("demowebshop"));

JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,500)");

driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("John");

driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("john@gmail.com");

WebElement qty = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
qty.clear();
qty.sendKeys("2");

driver.findElement(By.id("add-to-cart-button-2")).click();

String msg = driver.findElement(By.className("content")).getText();
Assert.assertTrue(msg.contains("The product has been added"));
}
}
