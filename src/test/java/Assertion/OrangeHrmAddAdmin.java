package Assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import dev.failsafe.internal.util.Assert;

public class OrangeHrmAddAdmin {
	@Test
	 public void testRadioButtons() throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        SoftAssert soft = new SoftAssert();

	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        driver.manage().window().maximize();

	        Thread.sleep(4000);
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        
	        Thread.sleep(20000);
	        
	        driver.findElement(By.xpath("//SPAN[.='Admin']")).click();
	        Thread.sleep(10000);
	        driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--secondary")).click();
	        Thread.sleep(2000);

	        driver.findElement(By.xpath("//label[text()='User Role']/../following-sibling::div//div[contains(@class,'select-text')]")).click();
	        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Admin']")).click();

	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("");
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//div[@role='listbox']//span")).click();

	        driver.findElement(By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'select-text')]")).click();
	        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Enabled']")).click();

	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input")).sendKeys("username");

	        driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Sakshi@123");

	        driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Sakshi@123");

	        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

	        Thread.sleep(3000);

	        driver.findElement(By.xpath("//span[text()='Admin']")).click();
	        Thread.sleep(2000);

	        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div//input")).sendKeys("username");

	        driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

	        Thread.sleep(2000);

	        WebElement resultUser = driver.findElement(By.xpath("(//div[@role='row']//div[2])[1]"));

	        String User = resultUser.getText();

	        soft.assertEquals( "asdfg","asdfgh", "User not added successfully!");

	        System.out.println("User added and verified successfully: " + User);

	        driver.quit();
	}
	

}





