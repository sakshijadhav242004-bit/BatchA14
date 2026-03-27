package TestNgFeatures;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting {

	public static WebDriver driver  = null;
	public void main() throws InterruptedException {

		String browser = "chrome";
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();		
		}
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
			
		}
		else if(browser.equals("edge")) {
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricents.com");
	}

}
