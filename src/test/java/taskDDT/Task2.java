package taskDDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Task2 
{
	
	public static boolean isPrime(Double num)
	{
		if(num<2) return false;
		for (int i=2;i<=num/2;i++)
			if(num%i==0) return false;
		return true;
	}
	@Test
	public void main() throws InterruptedException, EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\ADITI\\Documents\\DDTtask.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("task1");
		int row=sh.getPhysicalNumberOfRows();
		int col=sh.getRow(0).getPhysicalNumberOfCells();
		
		for (int i = 0; i < row; i++)
		{
		for (int j = 0; j < col; j++) 
		{
		 Double num = sh.getRow(i).getCell(j).getNumericCellValue();
		 if(isPrime(num))
			 System.out.println(num);
		 
		 
		}
		}
		
		}   
}
