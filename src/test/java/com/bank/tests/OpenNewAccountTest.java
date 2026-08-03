package com.bank.tests;

import com.bank.base.BaseTest;
import com.bank.pages.HomePage;
import com.bank.pages.LoginPage;
import com.bank.pages.OpenNewAccountPage;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bank.tests.LoginTest;

public class OpenNewAccountTest extends BaseTest{

	@Test
	public void verifyOpenNewAccount() {
		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = loginPage.login("para","para@123");
		OpenNewAccountPage openNewAccountPage = homePage.clickOpenNewAccountPage();
		openNewAccountPage.openNewAccount("SAVINGS", "18783");
		
		Assert.assertTrue(openNewAccountPage.isAccountCreated(),"Account creation failed.");
	}
}
