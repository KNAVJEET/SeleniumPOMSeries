package com.qa.corsearch.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.corsearch.errors.AppError;
import com.qa.corsearch.exceptions.CustomException;

// to initialize the driver

public class DriverFactory {
	
	public WebDriver driver;
	
	public Properties prop;
	
	public static ThreadLocal<WebDriver> tlDriver=new ThreadLocal<WebDriver>();
	
	public OptionManager optionManager;
	
	public WebDriver initDriver(Properties prop)
	{
		String browserName=prop.getProperty("browser");
		System.out.println("Browser Name : " + browserName);
		
		optionManager=new OptionManager(prop);
		
		ChainTestListener.log("Running Browser : " + browserName);
		
		switch(browserName.trim().toLowerCase())
		{
		 
		case "chrome":
			
			//driver=new ChromeDriver();
			tlDriver.set(new ChromeDriver(optionManager.getChromeOptions()));
			break;
			
		case "firefox":
			
			//driver=new FirefoxDriver();
			tlDriver.set(new FirefoxDriver(optionManager.getFirefoxOptions()));
			break;
			
		default:
			System.out.println(AppError.INVALID_BROWSER_MSG + " : " + browserName);
			throw new  CustomException("========= INVALID BROWSER ========");
		}
		
		
		getDriver().manage().deleteAllCookies();
		
		getDriver().manage().window().maximize();
		
		getDriver().get(prop.getProperty("urlQA"));
		
		//return driver;
		
		return getDriver();
	}
	
	
	public static WebDriver getDriver()
	{
		return tlDriver.get();
	}
	
	
	public Properties initPorp()
	{
		prop=new Properties();
		
		try {
			FileInputStream ip=new FileInputStream("./src/test/resources/config/config.properties");
			prop.load(ip);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return prop;
	}
	
	
	/**
	 * takesscreeshot
	 */
	 
	public static File getScreenshotFile()
	{
		File srcFile=((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE);
		return srcFile;
	}
	
	public static byte[] getScreenshotByte()
	{
		return ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
	}
	
	public static String getScreenshotBase64()
	{
		return ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BASE64);
	}

}
