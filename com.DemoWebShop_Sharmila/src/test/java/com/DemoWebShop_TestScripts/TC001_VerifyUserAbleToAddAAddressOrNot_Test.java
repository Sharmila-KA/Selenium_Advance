package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.BaseTest;
import com.DemoWebShop_POM.Address_Add_New_Page;
import com.DemoWebShop_POM.Addresses_Page;



public class TC001_VerifyUserAbleToAddAAddressOrNot_Test extends BaseTest {
	@Test
	public void addAddress() throws IOException, InterruptedException
	{
		System.out.println("add Address");
		webDriverUtility.javascriptScroll(driver, welcomePage.getAddressesLink());
		welcomePage.getAddressesLink().click();
		
		Addresses_Page addressesPage = new Addresses_Page(driver);
		addressesPage.getAddNewButton().click();
		
		Address_Add_New_Page addNew = new Address_Add_New_Page(driver);
		addNew.getFirstNameTextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 0));
		addNew.getLastNameTextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 1));
		addNew.getEmailTextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 2));
		webDriverUtility.selectByVisibleText(addNew.getCountryDropDown(),fUtil.readDataFromExcelFile("Sheet1",1, 3));
		addNew.getCityTextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 4));
		addNew.getAddress1TextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 5));
		addNew.getZipTextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 6));
		addNew.getPhoneNumberTextField().sendKeys(fUtil.readDataFromExcelFile("Sheet1",1, 7));
		addNew.getSaveButton().click();
		
		Thread.sleep(2000);
		webDriverUtility.webPageScreenShot(driver);
	}
	                                                                                                                               
	

}
