package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
	public Home_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(partialLinkText = "Log out")
	private WebElement LogoutLink;
	
	@FindBy(partialLinkText = "Addresses")
	private WebElement AddressesLink;

	public WebElement getLogoutLink() {
		return LogoutLink;
	}

	public WebElement getAddressesLink() {
		return AddressesLink;
	}
	
	

}
