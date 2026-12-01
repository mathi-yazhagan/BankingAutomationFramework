package com.bank.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.bank.base.BaseTest;
import com.bank.pages.HomePage;
import com.bank.pages.LoginPage;
import com.bank.pages.BillPayPage;


public class BillPayTest extends BaseTest {
		
	@Test
	public void verifyBillPayTest() {
		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = loginPage.login("para","para@123");
		BillPayPage billPayPage = homePage.clickBillPayPage();
		billPayPage.billPay("Mathi",
						    "Anna Nagar",
						    "Chennai",
						    "Tamil Nadu",
						    "600040",
						    "9876543210",
						    "18783",
						    "18783",
						    "500",
						    "18783");
//		Assert.assertTrue(billPayPage.clickSendTransferButton(), "The Amount not transfer.");
	}
}
