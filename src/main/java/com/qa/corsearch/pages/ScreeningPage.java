package com.qa.corsearch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.corsearch.constants.AppConstant;
import com.qa.corsearch.utils.ElementUtil;

public class ScreeningPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil;
	
	public ScreeningPage(WebDriver driver)
	{
		this.driver=driver;
		eleUtil=new ElementUtil(driver);
	}
	
	private final By submitQueryButton=By.xpath("//span[@title='Submit Query']");
	private final By selectDatabases=By.xpath("//div[@title='Select Databases'][1]");
	
	
	
	public boolean isSubmitQueryButtonExist()
	{
		WebElement ele=eleUtil.waitForElementVisible(submitQueryButton, AppConstant.DEFAULT_MEDIUM_TIME);
		return ele.isDisplayed();
	}
	
	
	public SelectDatabasesPage clickSelectDatabasesButton()
	{
		eleUtil.doClick(selectDatabases);
		return new SelectDatabasesPage(driver);
	}

}
