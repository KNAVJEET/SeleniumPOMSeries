package com.qa.corsearch.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.corsearch.base.BaseTest;

public class LoginPageTest extends BaseTest{
	
	@Test
	public void loginPageTitleTest()
	{
		String actTitle=loginPage.getLoginPageTitle();
		ChainTestListener.log("Title : " + actTitle);
		Assert.assertEquals(actTitle, "Home");
	}
	
	
	@Test
	public void loginPageURLTest()
	{
		String actURL=loginPage.getLoginPageUrl();
		Assert.assertTrue(actURL.contains("portal.test.corsearch.com"));
	}
	
	
	@Test
	public void isForgotPasswordLinkExistTest()
	{
		Assert.assertTrue(loginPage.isForgotPasswordLinkExist());
	}
	
	@DataProvider
	public Object[][] getCredentials()
	{
		return new Object[][] {
			
			{"navjeet.kumar+allazp9@corsearch.com", "Welcome1"},
			{"devintern7+izabella@gmail.com","Welcome1"}
			
		};
	}
	
	@Test
	public void loginTest()
	{
		inboxPage=loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		Assert.assertTrue(inboxPage.islogoutLinkExist());
	}
	
	
	/*@Test(dataProvider="getCredentials")
	public void loginTest(String username,String password)
	{
		inboxPage=loginPage.doLogin(username, password);
		Assert.assertTrue(inboxPage.islogoutLinkExist());
	}*/
	
	
	
	@Test
	public void logoutTest()
	{
		inboxPage.clickLogoutLink();
		Assert.assertTrue(loginPage.isForgotPasswordLinkExist());
	}

}
