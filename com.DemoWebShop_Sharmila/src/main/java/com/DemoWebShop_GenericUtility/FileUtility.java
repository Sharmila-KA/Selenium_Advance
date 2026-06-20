package com.DemoWebShop_GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String readDataFromPropertyFile(String key) throws IOException
	{
		FileInputStream fis = new FileInputStream(FrameWorkConstant.propertyFilePath);
	    Properties prop = new Properties();
	    prop.load(fis);
	    String value = prop.getProperty(key);
	    return value;
	}
	
	public String readDataFromExcelFile(String sheetName,int rowNumber,int cellNumber) throws  IOException
	{
		FileInputStream fis = new FileInputStream(FrameWorkConstant.excelFilePath);
		Workbook wb = WorkbookFactory.create(fis);
		String value = wb.getSheet(sheetName).getRow(rowNumber).getCell(cellNumber).getStringCellValue();
		return value;
		
	}

}
