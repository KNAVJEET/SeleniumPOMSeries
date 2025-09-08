package com.qa.corsearch.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.corsearch.factory.DriverFactory;
import com.qa.corsearch.pages.InboxPage;
import com.qa.corsearch.pages.LoginPage;
import com.qa.corsearch.pages.ScreeningPage;
import com.qa.corsearch.pages.SelectDatabasesPage;


@Listeners(ChainTestListener.class)
public class BaseTest {
	
	protected WebDriver driver;
	protected Properties prop;
	DriverFactory df;
	protected LoginPage loginPage;
	protected InboxPage inboxPage;
	protected ScreeningPage screeningPage;
	protected SelectDatabasesPage selectDatabasesPage;
	
	
	
	@Parameters({"browser"})
	@BeforeTest
	public void setUp(@Optional("chrome")String browserName)
	{
		df=new DriverFactory();
		
		prop=df.initPorp();
		
		if(browserName!=null)
		{
			prop.setProperty("browser", browserName);
		}
		
		driver=df.initDriver(prop);
		
		loginPage=new LoginPage(driver);
		
		screeningPage=new ScreeningPage(driver);
		
		selectDatabasesPage=new SelectDatabasesPage(driver);
	}
	
	
	@AfterMethod
	public void attachScreenshot(ITestResult result)
	{
		if(!result.isSuccess())
		{
			ChainTestListener.embed(DriverFactory.getScreenshotFile(), "image/png");
		}
	}
	
	
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}

}
