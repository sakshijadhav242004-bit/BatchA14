package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login1;

public class LoginModule1 {
	@Test
	public void main () throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Login1 log1 = new Login1(driver);
		log1.username1().sendKeys("Admin");
		log1.password1().sendKeys("admin123");
		log1.login_button1().click();
	}
}
