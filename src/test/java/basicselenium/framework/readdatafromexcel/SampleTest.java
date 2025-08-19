package basicselenium.framework.readdatafromexcel;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;



public class SampleTest 
{
	@Test
	public void sample() throws Exception
	{
		FileInputStream fis=new FileInputStream("F:\\QSP Course\\Selenium\\QSP_Selenium notes\\Book1.xlsx");
		//Open the workbook
		Workbook workbook = WorkbookFactory.create(fis);
		//open the sheet
		Sheet sheet = workbook.getSheet("Sheet1");
		//Navigate to row
		Row r = sheet.getRow(0);
		//Navigate to column
		Cell c = r.getCell(0);
		String data = c.getStringCellValue();
		System.out.println(data);
		
//		String data1=sheet.getRow(0).getCell(0).toString();
//		System.out.println(data1);
	}

}

