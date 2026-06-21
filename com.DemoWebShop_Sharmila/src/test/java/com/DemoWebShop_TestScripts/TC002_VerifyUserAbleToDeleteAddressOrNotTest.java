package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.BaseTest;
import com.DemoWebShop_POM.Addresses_Page;

public class TC002_VerifyUserAbleToDeleteAddressOrNotTest extends BaseTest {
	
	@Test
	public void deleteAddress() throws InterruptedException, IOException
	{
		System.out.println("delete Address");
		webDriverUtility.javascriptScroll(driver, homePage.getAddressesLink());
		homePage.getAddressesLink().click();
		
		Addresses_Page addressPage =  new Addresses_Page(driver);
		addressPage.getDeleteButton().click();
		
		wait.until(ExpectedConditions.alertIsPresent());
		webDriverUtility.switchToAlertToAccept(driver);
		
		Thread.sleep(2000);
		
		webDriverUtility.webPageScreenShot(driver);
	}
	

}
