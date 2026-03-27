package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

	public void readFromExcel() throws EncryptedDocumentException, IOException {
		FileInputStream fils = new FileInputStream("C:\\Selenium\\Dwslogin.xlsx");
		Workbook wb = WorkbookFactory.create(fils);
		Sheet sh = wb.getSheet("Sheet1");
		String email1 = sh.getRow(0).getCell(0).toString();
		System.out.println(email1);
		Sheet pwd1 = wb.getSheet("Sheet2");
		System.out.println(pwd1);
		String email2 = sh.getRow(0).getCell(1).toString();
		System.out.println(email2);
		Sheet pwd2 = wb.getSheet("Sheet1");
		System.out.println(pwd2);
		String email3 = sh.getRow(1).getCell(0).toString();
		System.out.println(email3);
		Sheet pwd3 = wb.getSheet("Sheet2");
		System.out.println(pwd3);
		
	}
}
