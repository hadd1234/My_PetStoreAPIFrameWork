package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	@DataProvider(name="UsersData")
	public Object[][] getAllData() throws IOException
	{
		String path = System.getProperty("user.dir")+"//testData//Usersdata.xlsx";
		ExlUtils xl=new ExlUtils(path, "sheet1");
		Object apidata[][]=xl.testData(path, "sheet1");
		return apidata;		
	}
	
	@DataProvider(name="UserNames")
	public String[] getUserNames() throws IOException
	{
		String path =System.getProperty("user.dir")+"//testData//Usersdata.xlsx";
		ExlUtils xl=new ExlUtils(path, "sheet1");
		int rowNum= xl.getRowCount();
		String apiData[]=new String[rowNum-1];
		for(int i=1; i<rowNum; i++)
		{
			apiData[i-1]= xl.getCellData(i, 1);
		}
		return apiData;
	}
	
	@DataProvider(name="StoreData")
	public Object[][] getAllStoreData() throws IOException
	{
		String path = System.getProperty("user.dir")+"//testData//Storedata.xlsx";
		ExlUtils xl=new ExlUtils(path, "sheet1");
		Object apidata[][]=xl.testData(path, "sheet1");
		return apidata;		
	}
	
	@DataProvider(name="StoreID")
	public String[] getStoreID() throws IOException
	{
		String path =System.getProperty("user.dir")+"//testData//Storedata.xlsx";
		ExlUtils xl=new ExlUtils(path, "sheet1");
		int rowNum= xl.getRowCount();
		String apiData[]=new String[rowNum-1];
		for(int i=1; i<rowNum; i++)
		{
			apiData[i-1]= xl.getCellData(i, 1);
		}
		return apiData;
	}
	
	@DataProvider(name="PetData")
	public Object[][] getAllPetData() throws IOException
	{
		String path = System.getProperty("user.dir")+"//testData//PetData.xlsx";
		ExlUtils xl=new ExlUtils(path, "sheet1");
		Object apidata[][]=xl.testData(path, "sheet1");
		return apidata;		
	}
	
	@DataProvider(name="PetID")
	public String[] getPetId() throws IOException
	{
		String path =System.getProperty("user.dir")+"//testData//PetData.xlsx";
		ExlUtils xl=new ExlUtils(path, "sheet1");
		int rowNum= xl.getRowCount();
		String apiData[]=new String[rowNum-1];
		for(int i=1; i<rowNum; i++)
		{
			apiData[i-1]= xl.getCellData(i, 1);
		}
		return apiData;
	}
}
