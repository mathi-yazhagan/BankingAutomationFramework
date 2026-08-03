package com.bank.tests;
import com.bank.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bank.pages.LoginPage;
import com.bank.pages.OpenNewAccountPage;
import com.bank.pages.HomePage;

public class LoginTest extends BaseTest {
	
	@Test
	public void verifyLogin() throws InterruptedException {
		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = loginPage.login("para","para@123");
		Thread.sleep(10000);
		
		Assert.assertTrue(homePage.isLoginSuccessful(), "Login failed: Accounts Overview page was not displayed");
		
	}
}
