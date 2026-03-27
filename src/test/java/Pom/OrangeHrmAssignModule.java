package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.pom.OrangeHrmAssign;


public class OrangeHrmAssignModule {

    @Test
    public void testAllModules() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        OrangeHrmAssign obj = new OrangeHrmAssign(driver);

        // LOGIN 
        obj.login("Admin", "admin123");
        Thread.sleep(3000);

        //  DASHBOARD VALIDATION 
        Assert.assertTrue(obj.isDashboardDisplayed(), "Dashboard not displayed");

        // ADMIN MODULE 
        obj.openAdmin();
        Thread.sleep(2000);
        obj.addUser("TestUser");
        Thread.sleep(2000);

        // PIM MODULE 
        obj.addEmployee("John", "Doe");
        Thread.sleep(2000);

        // LEAVE MODULE 
        obj.applyLeave();
        Thread.sleep(2000);

        //  LOGOUT 
        obj.logout();
        Thread.sleep(2000);

        driver.quit();
    }
}