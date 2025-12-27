package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {
	
	FileInputStream fin;
	
	FileOutputStream fout;
	
	XSSFWorkbook wb;
	
	XSSFSheet sh;
	
	XSSFRow row;
	
	XSSFCell cell;
	
	XSSFCellStyle style;
	
	String path;
	
	public ExcelUtilities(String path)
	{
		this.path=path;
	}
	
	public int getRowCount(String sheetName) throws IOException
	{
		
		fin = new FileInputStream(path);
		
		wb = new XSSFWorkbook(fin);
		
		sh= wb.getSheet(sheetName);
		
		int row= sh.getLastRowNum();
		
		fin.close();
		
		wb.close();
		
		return row;
	}

	public int getColumnCount(String sheetName,int r) throws IOException
	{
		
		fin = new FileInputStream(path);
		
		wb = new XSSFWorkbook(fin);
		
		sh= wb.getSheet(sheetName);
		
		int column= sh.getRow(r).getLastCellNum();
		
fin.close();
		
		wb.close();
		
		
		return column;
	}
	String data;
	public String getCellData(String sheetName,int r,int c) throws IOException
	{
		try
		{
		fin = new FileInputStream(path);
		
		wb = new XSSFWorkbook(fin);
		
		sh= wb.getSheet(sheetName);
		
		row = sh.getRow(r);
		 data =row.getCell(c).toString();
		}
		catch (Exception e) {
			// TODO: handle exception
			data="";
		}
fin.close();
		
		wb.close();
		
		
		return data;
	}
	
	public void setCellData(String sheet,int r,int c ,String data) throws IOException
	{
		File file = new File(path);
		
		if(!file.exists())
		{
			fout = new FileOutputStream(path);
			
			wb = new XSSFWorkbook();
			wb.write(fout);
		}
		fin = new FileInputStream(file);
		
		wb = new XSSFWorkbook(fin);
		
		if(wb.getSheetIndex(sheet)==-1)
		{
			sh= wb.createSheet(sheet);
		}
		
		sh=wb.getSheet(sheet);
		if(sh.getRow(r)==null)
		{
			row = sh.createRow(r);
		}
		
		row=sh.getRow(r);
		
		row.getCell(c).setCellValue(data);
		
		fout = new FileOutputStream(path);
		
		wb.write(fout);
		
		fout.close();
		wb.close();
		
	}
	
	public void setStyleGreen(String sheet,int r, int c) throws IOException
	{
		fin = new FileInputStream(path);
		wb = new XSSFWorkbook(fin);
		
		style=wb.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell = wb.getSheet(sheet).getRow(r).getCell(c);
		
		cell.setCellStyle(style);
		
		fout = new FileOutputStream(path);
		
		wb.write(fout);
		
		wb.close();
		fin.close();
		fout.close();
		
	}

	public void setStyleRed(String sheet,int r, int c) throws IOException
	{
		fin = new FileInputStream(path);
		wb = new XSSFWorkbook(fin);
		
		style=wb.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell = wb.getSheet(sheet).getRow(r).getCell(c);
		
		cell.setCellStyle(style);
		
		fout = new FileOutputStream(path);
		
		wb.write(fout);
		
		wb.close();
		fin.close();
		fout.close();
		
	}

	
}
