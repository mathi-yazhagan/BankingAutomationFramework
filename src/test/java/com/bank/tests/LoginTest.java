package com.bank.tests;
import com.bank.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bank.pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void verifyLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("mabank", "bank123");
		
		Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed: Accounts Overview page was not displayed");
	}
}
