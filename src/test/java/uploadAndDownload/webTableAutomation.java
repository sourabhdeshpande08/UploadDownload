package uploadAndDownload;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class webTableAutomation extends BaseTest{
	
	HomePage homePage;
	
	@Test
	public void webTableVerification() throws IOException, InterruptedException
	{
		
		homePage = new HomePage(driver);
		homePage.goTo();
		homePage.download();
		getData();
		homePage.upload();
		
		
	}
	
	@Test
	public void getData() throws IOException
	{
		
		FileInputStream fis = new FileInputStream("C:/Users/Sayali/Downloads/download.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sheet = wb.getSheetAt(0);

		Iterator<Row> rows = sheet.rowIterator();
		Cell cl;
		DataFormatter format = new DataFormatter();
		while(rows.hasNext())
		{
			
			Row row = rows.next();
			
			Iterator<Cell> cells = row.cellIterator();
			
			
			int k=0;
			int column=0;
			
			while(cells.hasNext())
			{
				Cell cell = cells.next();
				if(cell.getStringCellValue().equalsIgnoreCase("price"))
				{
					
					column=k;
					
					while(rows.hasNext())
					{
						Row r = rows.next();
						cl = r.getCell(column);
						
						String formattedCellValue = format.formatCellValue(cl);
						
						if(formattedCellValue.equalsIgnoreCase("345"))
						{
							
							
							 cl.setCellValue("350");
							
						}
						
					}
					
					
				}
				
				k++;
				
				
				
			}
			
			
			
		}
		
		
		FileOutputStream fos = new FileOutputStream("C:/Users/Sayali/Downloads/download.xlsx");
		wb.write(fos);
		fos.close();
		wb.close();
		
		
		
	}

	
	
	

}
