package api.utilities;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExlUtils 
{
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	public ExlUtils(String excelpath, String sheetName) throws IOException
	{
		try
		{
			workbook = new XSSFWorkbook(excelpath);
			sheet = workbook.getSheet(sheetName);
		} catch (IOException e) 
		{
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
	}
	
	public int getRowCount() 
	{
		int rowCount =0;
		try 
		{
			rowCount = sheet.getPhysicalNumberOfRows();
			System.out.println("No of row count: "+rowCount);
		} catch (Exception e) 
		{
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		return rowCount;
	}
	
	public int getColCount()
	{
		int colCount = 0;
		try 
		{
			colCount = sheet.getRow(0).getPhysicalNumberOfCells();
			System.out.println("No of columns: " + colCount);
		} catch (Exception e)
		{
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		return colCount;
	}
	
	public String getCellData(int rownum, int cellnum)
	{
		String cellData = "";
		try 
		{
			cellData = sheet.getRow(rownum).getCell(cellnum).getStringCellValue();
			System.out.println("Cell Data is: " + cellData);
		} catch (Exception e) 
		{
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		return cellData;
	}

	
	public Object[][] testData(String excelPath, String sheetName) throws IOException 
	{
		ExlUtils excel = new ExlUtils(excelPath, sheetName);
		int rowCount = excel.getRowCount();
		int colCount = excel.getColCount();
		Object[][] data = new Object[rowCount-1][colCount];
		
		for(int i=1; i<rowCount; i++)
		{
			for(int j=0; j<colCount; j++)
			{
				String cellData = excel.getCellData(i, j);
				data[i-1][j]=cellData;
			}
			System.out.println();
		}		
		return data;
	}

}
