package com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.DemoWebShop_POM.Home_Page;
import com.DemoWebShop_POM.Login_Page;
import com.DemoWebShop_POM.Welcome_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	public WebDriver driver;
	public static WebDriver sDriver;
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	public FileUtility fUtil  = new FileUtility();
	public Welcome_Page welcomePage;
	public Login_Page loginPage;
	public Home_Page homePage;
	public WebDriverUtility webDriverUtility = new WebDriverUtility();
	public WebDriverWait wait;
	
	@BeforeSuite
	public void BeforeSuite()
	{
		System.out.println("BeforeSuite");
	}
	
	@BeforeTest
	public void BeforeTest()
	{
		System.out.println("For report generation---before");
		spark = new ExtentSparkReporter(FrameWorkConstant.reportPath);
		report = new ExtentReports();
		report.attachReporter(spark);
	    test = report.createTest("DempoWebShop Address");
	}
	
	@BeforeClass
	public void BeforeClass() throws IOException
	{
		System.out.println("For launch browser---before");
//		String browser = fUtil.readDataFromPropertyFile("browser");
//		String url = fUtil.readDataFromPropertyFile("url");
		
		String browser = System.getProperty("browser");
		String url = System.getProperty("url");
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		sDriver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		
	}
	@BeforeMethod
	public void BeforeMethod() throws IOException
	{
		System.out.println("For login---before");
		welcomePage = new Welcome_Page(driver);
		welcomePage.getLoginLink().click();
		loginPage = new Login_Page(driver);
		loginPage.getEmailTextfield().sendKeys(fUtil.readDataFromPropertyFile("username"));
		loginPage.getPasswordTextField().sendKeys(fUtil.readDataFromPropertyFile("password"));
		loginPage.getLoginButton().click();
		
		 homePage = new Home_Page(driver);
		
	}
	@AfterMethod
	public void AfterMethod() throws InterruptedException
	{
		System.out.println("For login---after");
		Thread.sleep(2000);
		homePage.getLogoutLink().click();
	}
	@AfterClass
	public void AfterClass() throws InterruptedException
	{
		System.out.println("For launch browser---after");
		Thread.sleep(2000);
		driver.quit();
	}
	@AfterTest
	public void AfterTest()
	{
		System.out.println("For report generation---before");
		report.flush();
	}
	
	@AfterSuite
	public void AfterSuite()
	{
		System.out.println("AfterSuite");
	}

}
