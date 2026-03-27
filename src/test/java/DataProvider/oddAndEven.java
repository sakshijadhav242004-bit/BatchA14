package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class oddAndEven {

    @Test
    public void readexcel() throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("C:\\Selenium\\No.xlsx");

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sh = wb.getSheet("Sheet1");

        int rows = sh.getLastRowNum();

        for(int i=0; i<=rows; i++)
        {
            Row row = sh.getRow(i);

            for(int j=0; j<2; j++)   
            {
                int num = (int) row.getCell(j).getNumericCellValue();

                if(num % 2 == 0)
                {
                    System.out.println(num + " is Even");
                }
                else
                {
                    System.out.println(num + " is Odd");
                }
            }
        }

    }
}