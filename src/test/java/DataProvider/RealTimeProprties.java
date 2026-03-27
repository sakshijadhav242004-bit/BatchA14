package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class RealTimeProprties {

	public static WebDriver driver;
	
	@Test
	public void login() throws IOException {
		Properties prop = new Properties();
		FileInputStream fils = new FileInputStream(".src\\test\\resources\\Configuration.properties");
		//step-3 load inside properties
				prop.load(fils);
				
				//step-4 read data
				String browser = prop.getProperty("browser");
				String url = prop.getProperty("url");
				String username = prop.getProperty("username");
				String password = prop.getProperty("password");
				System.out.println(password);
				
				if(browser.equalsIgnoreCase("Chrome")) {
					driver=new ChromeDriver();
				}
				else if(browser.equalsIgnoreCase("edge")) {
					driver=new EdgeDriver();
				}
				else if(browser.equalsIgnoreCase("firefox")) {
					driver=new FirefoxDriver();
				}
				
	}
	
}
