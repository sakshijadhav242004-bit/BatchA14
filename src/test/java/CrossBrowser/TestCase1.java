package CrossBrowser;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

public class TestCase1 extends DwsLogin{

	public void tc_001() {
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	}
	
	@Test
	public void main(String[] args) {

		System.out.println("tc");
	}

}
