package taskDDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Task5 {

	public void countChar(String val)
	{
		 int cnt=0;
			boolean [] trace=new boolean[val.length()];
			char ch[]=val.toCharArray();
			for(int k=0;k<ch.length;k++)
			{
				if(trace[k]) continue;
				 cnt=1;
				for(int l=k+1;l<ch.length;l++)
				{
					if(ch[k]==ch[l])
					{
						cnt++;
						trace[l]=true;
					}
				}
				System.err.println(ch[k]+":"+cnt);
			}
		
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
		 String val = sh.getRow(i).getCell(j).toString().trim();
		 countChar(val);
		 System.err.println("____________");
		}
		}
		
		}   
}
