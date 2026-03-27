package DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DifferentData {
	
	public Object[][] sender(){
		Object[][] obj = new Object[3][2];
		obj[0][0]="admin1@gmail.com";
		obj[0][1]="admin1";
		obj[1][0]="admin2@gmail.com";
		obj[1][1]="admin2";
		obj[2][0]="admin3@gmail.com";
		obj[2][1]="admin3";
		return obj;
	}
	
	@Test(dataProvider = "dwslogin")
	public void reciver(String username, String password) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
		driver.close();
	}

}
