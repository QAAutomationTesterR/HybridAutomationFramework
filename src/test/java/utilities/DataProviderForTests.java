package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderForTests {
	
	String path =System.getProperty("user.dir")+"\\testData\\userTestData.xlsx";
	
	@DataProvider(name="AppTestData")
	public String[][] testdata() throws IOException
	
	
	{
		
		ExcelUtilities util = new ExcelUtilities(path);
		
	int rows=	util.getRowCount("Data");
	
	System.out.println("Row Count is :"+ rows);
	
	
	
	int col = util.getColumnCount("Data", 1);
	
	System.out.println("Column Count is :"+ col);
	
	
	String [][] data = new String[rows][col];
	
	for(int i=1;i<=rows;i++)
	{
		for(int j=0;j<col;j++)	
		{
			data [i-1][j]= util.getCellData("Data", i, j);
		}
	}
	
		
	return data;	
	}

}
