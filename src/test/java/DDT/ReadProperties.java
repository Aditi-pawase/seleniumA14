package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadProperties 
{
	@Test
	public void properties() throws IOException
	{
		Properties prop= new Properties();
		FileInputStream fis =new FileInputStream(".\\src\\test\\resources\\configuration.properties");
		prop.load(fis);
		String browser=prop.getProperty("browser");
		String url=prop.getProperty("url");
		String username=prop.getProperty("username");
		String password =prop.getProperty("password");
		System.out.println(browser);
		System.out.println(url);
		System.out.println(username);
		System.out.println(password);
		
		
		
	}
}
