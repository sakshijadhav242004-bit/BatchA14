package DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterazion1 {

	public static WebDriver driver;
	@Test
	public void main(String browser) {
		if(browser.equalsIgnoreCase(browser)) {
			driver = new ChromeDriver();	
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();	
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();	
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));  //implicitely wait
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("sakshi24@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("sakshi24");
		driver.findElement(By.cssSelector(".button-1.login-")).click();

	}

}
