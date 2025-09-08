package com.qa.corsearch.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.corsearch.base.BaseTest;
import com.qa.corsearch.constants.AppConstant;


public class InboxPageTest extends BaseTest{
	
	@DataProvider
	public Object[][] getCredentials()
	{
		return new Object[][] {
			
			{"navjeet.kumar+allazp9@corsearch.com", "Welcome1"},
			{"devintern7+izabella@gmail.com","Welcome1"}
			
		};
	}
	
	@BeforeClass
	public void inboxPageSetup()
	{
		inboxPage=loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	
	}
	
	@Test
	public void isLogoutLinkExistTest()
	{
		Assert.assertTrue(inboxPage.islogoutLinkExist());
	}
	
	@DataProvider
	public Object[][] getTabsName()
	{
		return new Object[][] {
			
			{"Saved Screenings"}	
		};
	}
	
	@Test(dataProvider="getTabsName")
	public void inboxPageTabs(String tabName)
	{
		List<String> actTabs=inboxPage.getInboxPageTabs();
		Assert.assertEquals(actTabs.size(),8);
		Assert.assertEquals(actTabs,AppConstant.expectedInboxPageTabsList);
		
		inboxPage.inboxClickTab(tabName);
		
		inboxPage.isStartNewScreeningLinkExist();
		
		inboxPage.clickStartNewScreeningLink();
	}
	
	/*@Test
	public void jnboxPageClickTabs()
	{
		inboxPage.inboxClickTab();
	}
	
	
	@Test
	public void kStartNewScreeningLinkExistTest()
	{
		Assert.assertTrue(inboxPage.isStartNewScreeningLinkExist());
	}*/

}
