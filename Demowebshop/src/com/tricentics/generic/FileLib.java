package com.tricentics.generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class FileLib  {
	@Test
	public String readPropertyData(String key) throws IOException
	{
		FileInputStream fis =new FileInputStream("./testdata/commondata.properties");
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;	
	}
	
	@Test
	public String readExcelDAta(String sheet, int row, int cell) throws IOException
	{
		FileInputStream fis =new FileInputStream("./testdata/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	
	@Test
	public void writeDataIntoExcel(String sheet, int row, int cell,String value) throws IOException
	{
		FileInputStream fis =new FileInputStream("./testdata/testscripts.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheet).getRow(row).getCell(cell).setCellValue(value);
		FileOutputStream fos=new FileOutputStream("./testdata/testscripts.xlsx");
		wb.write(fos);
		wb.close();
	}
}
