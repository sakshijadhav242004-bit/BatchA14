package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

@Listeners(com.crm.Listeners.TakeScreeshotWithListeners.class)
public class TestCaseWithScreenshot extends DwsLogin{
	
	@Test(priority=0)
	public void main1() {
		System.out.println("I am main1");
	}

	@Test(priority=1)
	public void main2() {
		System.out.println("I am main2");
		fail();
	}

	@Test(priority=2,dependsOnMethods = "main2")
	public void main3() {
		System.out.println("I am main3");
	}

}
