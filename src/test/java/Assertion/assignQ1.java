package Assertion;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class assignQ1 {
	    @Test
	    public void testRadioButtons() {

	        WebDriver driver = new ChromeDriver();
	        SoftAssert soft = new SoftAssert();

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.manage().window().maximize();

	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("riyuroy24@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("riyu2440");
	        driver.findElement(By.cssSelector("input.login-button")).click();

	        WebElement excellent = driver.findElement(By.id("pollanswers-1"));
	        excellent.click();
	        soft.assertTrue(excellent.isSelected());

	        WebElement good = driver.findElement(By.id("pollanswers-2"));
	        good.click();
	        soft.assertTrue(good.isSelected());

	        WebElement poor = driver.findElement(By.id("pollanswers-3"));
	        poor.click();
	        soft.assertTrue(poor.isSelected());
	        
	        WebElement veryBad = driver.findElement(By.id("pollanswers-4"));
            veryBad.click();
	        soft.assertTrue(veryBad.isSelected());

	        Assert.assertTrue(veryBad.isSelected());

	        driver.findElement(By.linkText("Log out")).click();
	        driver.close();

	        soft.assertAll();
	    }
	}