package com.qa.corsearch.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.corsearch.base.BaseTest;

public class ScreeningPageTest extends BaseTest{
	
	@BeforeClass
	public void inboxPageSetup()
	{
		inboxPage=loginPage.doLogin("navjeet.kumar+allazp9@corsearch.com", "Welcome1");
	
	}
	
	@Test
	public void clickStartNewScreeningLink()
	{
		screeningPage=inboxPage.clickStartNewScreeningLink();	
	}
	
	
	@Test
	public void isNewScreeningPageLoaded()
	{
		boolean status=screeningPage.isSubmitQueryButtonExist();
		Assert.assertTrue(status);
	}

}
