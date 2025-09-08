package com.qa.corsearch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.corsearch.constants.AppConstant;
import com.qa.corsearch.utils.ElementUtil;

public class LoginPage {
	
	private WebDriver driver;
	
	private ElementUtil eleUtil;
	
	private final By userID=By.xpath("//input[@id='loginId']");
	private final By password=By.xpath("//input[@id='password']");
	private final By login=By.xpath("//button[@class=' button CV91_btnLogin_bg']");
	private final By forgotPwdLink=By.xpath("//div[@class='forgot-link-wrap']//a");
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		
		eleUtil=new ElementUtil(driver);
	}
	
	
	public String getLoginPageTitle()
	{
		String title=eleUtil.waitForTitleIs(AppConstant.LOGIN_PAGE_TITLE, AppConstant.DEFAULT_SHORT_TIME);
		
		System.out.println("Login Page Title :- " + title);
		return title;
	}
	
	
	public String getLoginPageUrl()
	{
		String url=eleUtil.waitForURLContains(AppConstant.LOGIN_PAGE_FRACTION_URL, AppConstant.DEFAULT_SHORT_TIME);
		
		System.out.println("Login Page url :- " + url);
		return url;
	}
	
	
	public boolean isForgotPasswordLinkExist()
	{
		return eleUtil.isElementDisplayed(forgotPwdLink);
	}
	
	
	public InboxPage doLogin(String username,String pwd)
	{
		System.out.println("Application Credentials: " + username + " : " + pwd);
		
		eleUtil.waitForElementVisible(userID, AppConstant.DEFAULT_SHORT_TIME).sendKeys(username);
		driver.findElement(password).sendKeys(pwd);
		
		eleUtil.doClick(login);
		return new InboxPage(driver);   //Page Chaining Method
	}
	
	

}
