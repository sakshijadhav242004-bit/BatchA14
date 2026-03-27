package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardassertEquals {

	@Test
	public void main() throws InterruptedException{
	       String expected_results_url="https://demowebshop.tricentis.com/";
	       WebDriver driver = new ChromeDriver();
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
