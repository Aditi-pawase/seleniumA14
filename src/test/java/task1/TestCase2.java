package task1;
import java.util.List;
import org.openqa.selenium.*;
import org.testng.annotations.Test;

public class TestCase2 extends BaseClass {

@Test
public void socialLinks() {

JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,800)");

List<WebElement> links =
driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

for(WebElement link : links)
{
link.click();
driver.navigate().back();
}
}
}