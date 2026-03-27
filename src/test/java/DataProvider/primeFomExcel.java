package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class primeFomExcel {

    @Test
    public void readexcel() throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("C:\\Selenium\\No.xlsx");

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sh = wb.getSheet("Sheet1");

        int rows = sh.getLastRowNum();

        for(int i=0; i<=rows; i++)
        {
            int num1 = (int) sh.getRow(i).getCell(0).getNumericCellValue();
            int num2 = (int) sh.getRow(i).getCell(1).getNumericCellValue();

            if(isPrime(num1))
                System.out.println(num1);

            if(isPrime(num2))
                System.out.println(num2);
        }

    }

    public boolean isPrime(int num)
    {
        if(num <= 1)
            return false;

        for(int i=2; i<=num/2; i++)
        {
            if(num % i == 0)
                return false;
        }

        return true;
    }
}
