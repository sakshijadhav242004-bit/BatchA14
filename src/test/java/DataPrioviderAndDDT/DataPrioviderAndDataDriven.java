package DataPrioviderAndDDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataPrioviderAndDataDriven {
	@DataProvider(name="dwslogin")
	public Object[][] sender() throws EncryptedDocumentException, IOException {
		
		Object[][] obj = new Object[3][2];
		FileInputStream fils = new FileInputStream("C:\\Selenium\\Dwslogin.xlsx");
		Workbook wb = WorkbookFactory.create(fils);
		Sheet sh = wb.getSheet("Sheet1");
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[0][1]=sh.getRow(0).getCell(1).toString();
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[1][1]=sh.getRow(1).getCell(1).toString();
		obj[2][0]=sh.getRow(2).getCell(0).toString();
		obj[2][1]=sh.getRow(2).getCell(1).toString();
		return null;
	}
	
	@Test(dataProvider = "dwslogin")
		public void reciver(String username, String password) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15))
	}
}
