package com.DemoWebShop_GenericUtility;

public interface FrameWorkConstant {
	javaUtiltiy jLib = new javaUtiltiy();
	
	String propertyFilePath = "./src/test/resources/testData/commonData.properties";
	String excelFilePath = "./src/test/resources/testData/AddressData.xlsx";
	String screenshotPath = "./screenshots/"+jLib.dataAndTime()+".png";
	String reportPath = "./reports/"+jLib.dataAndTime()+".html";
}
