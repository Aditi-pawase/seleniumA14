package taskDDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Task3 
{
	public String reversed(String str)
	{
		
		String res="";
		char ch[]=str.toCharArray();
		for(int i=ch.length-1;i>=0;i--)
		{
			res+=ch[i];
		}
		return res;
	}
	@Test
	public void main() throws InterruptedException, EncryptedDocumentException, IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\ADITI\\Documents\\DDTtask.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet2");
		int row=sh.getPhysicalNumberOfRows();
		int col=sh.getRow(0).getPhysicalNumberOfCells();
		
		for (int i = 0; i < row; i++)
		{
		for (int j = 0; j < col; j++) 
		{
		 String val = sh.getRow(i).getCell(j).toString();
		 System.out.println(reversed(val));
	
		}
		}
		
		}   
}
