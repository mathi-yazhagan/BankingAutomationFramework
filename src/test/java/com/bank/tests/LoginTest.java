package com.bank.tests;
import com.bank.base.BaseTest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.bank.pages.LoginPage;
import com.bank.pages.OpenNewAccountPage;
import com.bank.utilities.TestDataProvider;
import com.bank.utils.ExcelUtility;
import com.bank.pages.HomePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Listeners(com.bank.listeners.TestListener.class)
public class LoginTest extends BaseTest {
	
	private static final Logger logger = LogManager.getLogger(LoginTest.class);
	
	@Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
	public void verifyLogin(String username, String password) throws InterruptedException, IOException {
		
		logger.info("========= Login Test Started =========");
		LoginPage loginPage = new LoginPage(driver);
		
		logger.info("Entering valid username and password");
		HomePage homePage = loginPage.login(username,password);
		Thread.sleep(10000);
		
		logger.info("Verifying Accounts Overview page");
		Assert.assertTrue(homePage.isLoginSuccessful(), "Login failed: Accounts Overview page was not displayed");
		
		logger.info("Login Successful");
		
		logger.info("========= Login Test Completed =========");
		
	}
}
