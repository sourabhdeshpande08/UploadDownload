package uploadAndDownload;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;
import org.testng.annotations.Test;

public class webTableAutomation extends BaseTest{
	
	HomePage homePage;
	
	@Test
	public void webTableVerification() throws IOException, InterruptedException
	{
		String filepath = "C:/Users/Sayali/Downloads/download.xlsx";
		String updatedCellValue = "400";
		
		homePage = new HomePage(driver);
		homePage.goTo();
		homePage.download();
		int row = rowNumber(filepath,"apple");
		int col = colNumber(filepath,"price");
		Assert.assertTrue(updatedCell(filepath,row, col, updatedCellValue));
		homePage.upload();
		
		
	}
	
	
	
	public int rowNumber(String filepath,String fruitName) throws IOException
	{
		
		FileInputStream fis = new FileInputStream(filepath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		 XSSFSheet sheet = wb.getSheet("Sheet1");
		 Iterator<Row> rows = sheet.rowIterator();
		
		int k=0;
		int rowCount = 0;		 
		 while(rows.hasNext())
		 {
			 
			 Row row = rows.next();
			 Iterator<Cell> cells = row.cellIterator();
			 
			 while(cells.hasNext())
			 {
				Cell cell = cells.next();
				 if(cell.getCellType().equals(CellType.STRING) && cell.getStringCellValue().equalsIgnoreCase(fruitName)) 
				 {
					 
					 rowCount = k;
					 	
					 
					 
				 }
				 
			 }
			 
			 k++;
		 }
		
		
		return rowCount;
		
		
	}
	
	
	
	public int colNumber(String filepath, String colText) throws IOException
	{
		
		FileInputStream fis = new FileInputStream(filepath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		 XSSFSheet sheet = wb.getSheet("Sheet1");
		 Row firstRow = sheet.getRow(0);
		 
		 Iterator<Cell> cells = firstRow.cellIterator();
		 int k=0;
		 int colCount=0;
		 
		 while(cells.hasNext())
		 {
			 
			 Cell cell = cells.next();
			 if(cell.getCellType().equals(CellType.STRING) && cell.getStringCellValue().equalsIgnoreCase(colText))
			 {
				 
				 colCount = k;
				 
			 }
			 
			 k++;
			 
		 }
			 
		
		return colCount;
		
		
	}
	
	
	public boolean updatedCell(String filepath,int row, int col, String updatedCellValue) throws IOException
	{
		FileInputStream fis = new FileInputStream(filepath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		 XSSFSheet sheet = wb.getSheet("Sheet1");
		XSSFRow rowNum = sheet.getRow(row);
		
		XSSFCell cellNum = rowNum.getCell(col);
		
		cellNum.setCellValue(updatedCellValue);
		FileOutputStream fos = new FileOutputStream(filepath);
		wb.write(fos);
		fos.close();
		wb.close();
		return true;
		
		
	}
	
	

}
