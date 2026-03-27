package DataPrioviderAndDDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class DataPrioviderAndDataDriven1 {

	@DataProvider(name="dwslogin")
	public Object[][] sender() throws EncryptedDocumentException, IOException {
		
		FileInputStream fils = new FileInputStream("C:\\Selenium\\Dwslogin.xlsx");
		Workbook wb = WorkbookFactory.create(fils);
		Sheet sh = wb.getSheet("Sheet1");
		int row =sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row+"==="+column);
		Object[][] obj1 = new Object[row][column];
		for(int i =0; i<row ; i++) {
			for(int j =0; i<column ; j++) {
				obj1[i][j]= sh.getRow(i).getCell(j).toString();
			}
		}
		return obj1;
	}
}