package com.bank.tests;
import com.bank.base.BaseTest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bank.pages.LoginPage;
import com.bank.pages.OpenNewAccountPage;
import com.bank.utilities.TestDataProvider;
import com.bank.utils.ExcelUtility;
import com.bank.pages.HomePage;

public class LoginTest extends BaseTest {
	
	@Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
	public void verifyLogin(String username, String password) throws InterruptedException, IOException {
		
		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = loginPage.login(username,password);
		Thread.sleep(10000);
		
		Assert.assertTrue(homePage.isLoginSuccessful(), "Login failed: Accounts Overview page was not displayed");
		
	}
}
