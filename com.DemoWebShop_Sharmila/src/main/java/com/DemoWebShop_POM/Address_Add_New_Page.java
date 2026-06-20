package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Address_Add_New_Page {
	public Address_Add_New_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "Address_FirstName")
	private WebElement FirstNameTextField;
	
	@FindBy(id = "Address_LastName")
	private WebElement LastNameTextField;
	
	@FindBy(id = "Address_Email")
	private WebElement EmailTextField;
	
	@FindBy(id = "Address_CountryId")
	private WebElement CountryDropDown;
	
	@FindBy(id = "Address_City")
	private WebElement CityTextField;
	
	@FindBy(id="Address_Address1")
	private WebElement Address1TextField;
	
	@FindBy(id="Address_ZipPostalCode")
	private WebElement ZipTextField;
	
	@FindBy(id="Address_PhoneNumber")
	private WebElement PhoneNumberTextField;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement SaveButton;

	public WebElement getFirstNameTextField() {
		return FirstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return LastNameTextField;
	}

	public WebElement getEmailTextField() {
		return EmailTextField;
	}

	public WebElement getCountryDropDown() {
		return CountryDropDown;
	}

	public WebElement getCityTextField() {
		return CityTextField;
	}

	public WebElement getAddress1TextField() {
		return Address1TextField;
	}

	public WebElement getZipTextField() {
		return ZipTextField;
	}

	public WebElement getPhoneNumberTextField() {
		return PhoneNumberTextField;
	}

	public WebElement getSaveButton() {
		return SaveButton;
	}
	

}
