package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardassertNullANDNotNull {

	public static WebDriver driver = null;     //declare global var
	@Test
	public void main() throws InterruptedException{
		assertNull(driver,"it does not contain null");
		System.out.println("it contains null");
	       String expected_results_url="https://demowebshop.tricentis.com/";
	       WebDriver driver = new ChromeDriver();
	       
	       assertNotNull(driver,"contains null");
	       System.out.println();
	       
	       driver.manage().window().maximize();
	       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	       driver.get("https://demowebshop.tricentis.com");
	       Thread.sleep(2000);
	       String actual_url = driver.getCurrentUrl();
	       //assertEquals(actual_url,expected_results_url);
	       assertNotEquals(actual_url,expected_results_url);
	       System.out.println("I am dws");
	      
	}
}




