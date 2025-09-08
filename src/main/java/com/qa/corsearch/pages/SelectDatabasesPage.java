package com.qa.corsearch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.corsearch.constants.AppConstant;
import com.qa.corsearch.utils.ElementUtil;

public class SelectDatabasesPage {
	
	private WebDriver driver;
	private ElementUtil eleUtil;
	
	public SelectDatabasesPage(WebDriver driver)
	{
		this.driver=driver;
		eleUtil=new ElementUtil(driver);
	}
	
	private final By selectDatabasesCheckbox=By.xpath("//span[text()='Select Databases']");
	
	
	public boolean isSelectDatabasesPageLoaded()
	{
		WebElement ele=eleUtil.waitForElementVisible(selectDatabasesCheckbox,  AppConstant.DEFAULT_MEDIUM_TIME);
		return eleUtil.isElementDisplayed(ele);
		
	}

}
