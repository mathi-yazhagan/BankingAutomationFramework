package com.bank.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bank.base.BaseTest;
import com.bank.pages.HomePage;
import com.bank.pages.LoginPage;
import com.bank.pages.TransferFundsPage;

public class TransferFundsTest extends BaseTest{

	@Test
	public void verifyTransferFunds() {
		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = loginPage.login("para","para@123");
		TransferFundsPage transferFundsPage = homePage.clickTransferFunds();
		transferFundsPage.transferFunds("500","1988","1988");
		
		Assert.assertTrue(transferFundsPage.isAmountTransferred(), "Transfer Funds page was not displayed.");
	}
}
