package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class RemoveDublicate {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("C:\\Selenium\\Names.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");

		int rows = sh.getPhysicalNumberOfRows();
		int cols = sh.getRow(0).getPhysicalNumberOfCells();

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {

				String name = sh.getRow(i).getCell(j).toString();
				System.out.println("Word: " + name);

				String result = "";

				for (int k = 0; k < name.length(); k++) {
					char ch = name.charAt(k);

					if (result.indexOf(ch) == -1) {
						result = result + ch;
					}
				}

				System.out.println("After removing duplicates: " + result);
				System.out.println("------------------");
			}
		}

		wb.close();
	}
}
