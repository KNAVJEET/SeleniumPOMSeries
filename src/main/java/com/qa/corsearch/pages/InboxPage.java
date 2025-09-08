package com.qa.corsearch.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.corsearch.constants.AppConstant;
import com.qa.corsearch.utils.ElementUtil;

public class InboxPage {
	
	private WebDriver driver;
	
	private ElementUtil eleUtil;
	
	public InboxPage(WebDriver driver)
	{
		this.driver=driver;	
		eleUtil=new ElementUtil(driver);
		
	}
	
	
	private final By header=By.xpath("//span[@class='I2-inbox-text']");
	
	private final By logoutLink=By.xpath("//li[@id='UH_gen_header_Li_Logout']//span");
	
	private final By tabs=By.xpath("//ul[@class='Inb_tabs_ul']//li[contains(@id,'I3')]");
	
	private final By startNewScreeningLink=By.xpath("//a[@id='I3_NewScreening' and text()='Start New Screening']");
	
	
	public List<String> getInboxPageTabs()
	{
		List<WebElement> totalTabs=driver.findElements(tabs);
		System.out.println("Total tabs => " + totalTabs.size());
		
		while(totalTabs.size()==0)
		{
			totalTabs=driver.findElements(tabs);
		}
		
		System.out.println("Total tabs => " + totalTabs.size());
		
		List<String> tabsList=new ArrayList<>();
		
		for(int i=0;i<totalTabs.size();i++)
		{
			String text=totalTabs.get(i).getText();
			System.out.println("Text ====> " + text);
			String split_text=eleUtil.stringSplit(text, " \\(", 0);
			tabsList.add(split_text);
		}
		
		return tabsList;
	}
	
	
	public ScreeningPage inboxClickTab(String tabName)
	{
		eleUtil.clickElement(tabs, tabName);
		return new ScreeningPage(driver);
	}
	
	
	public boolean isStartNewScreeningLinkExist()
	{
		WebElement ele=eleUtil.waitForElementVisible(startNewScreeningLink, AppConstant.DEFAULT_MEDIUM_TIME);
		return eleUtil.isElementDisplayed(ele);
		
	}
	
	
	public boolean islogoutLinkExist()
	{
		WebElement ele=eleUtil.waitForElementVisible(logoutLink, AppConstant.DEFAULT_MEDIUM_TIME);
		return eleUtil.isElementDisplayed(ele);
		
	}
	
	
	public void clickLogoutLink()
	{
		eleUtil.doClick(logoutLink);
	}
	
	
	public ScreeningPage clickStartNewScreeningLink()
	{
		eleUtil.doClick(startNewScreeningLink);
		
		return new ScreeningPage(driver);
	}
	
	
	public boolean isheadertextExist()
	{
		return eleUtil.isElementDisplayed(header);
	}
	
	

}
