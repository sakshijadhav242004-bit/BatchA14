package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class countOfCharReaddfromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("C:\\Selenium\\Names.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");

		int rows = sh.getPhysicalNumberOfRows();
		int cols = sh.getRow(0).getPhysicalNumberOfCells();

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {

				String name = sh.getRow(i).getCell(j).toString().toLowerCase();
				System.out.println("Word: " + name);

				boolean visited[] = new boolean[name.length()];

				for (int k = 0; k < name.length(); k++) {

					if (visited[k] == true)
						continue;

					int count = 1;

					for (int l = k + 1; l < name.length(); l++) {
						if (name.charAt(k) == name.charAt(l)) {
							count++;
							visited[l] = true;
						}
					}

					System.out.println(name.charAt(k) + " = " + count);
				}

				System.out.println("------------------");
			}
		}

		wb.close();
	}
}