package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;

public class LoginModule {
	@Test
	public void main () throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmliveH4.com/web/index.php/auth/login");
		
		Login log = new Login(driver);
		log.username.sendKeys("Admin");
		log.password.sendKeys("admin123");
		log.login_button.click();
	}

	

}
