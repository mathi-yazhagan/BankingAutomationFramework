package com.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	private WebDriver driver;
	private By accountsOverviewHeading = By.xpath("//a[text()='Accounts Overview']");
	private By openNewAccountLink = By.linkText("Open New Account");
	private By transferFundsLink = By.xpath("//a[text()='Transfer Funds']");
	private By billPayPageLink = By.xpath("//a[text()='Bill Pay']");
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public boolean isLoginSuccessful() {
		return driver.findElement(accountsOverviewHeading).isDisplayed();
	}
	
	//This is OpenNewAccount link method.
	public OpenNewAccountPage clickOpenNewAccountPage() {
		driver.findElement(openNewAccountLink).click();
		return new OpenNewAccountPage(driver);
	}

	//This is TransderFunds link method.
	public TransferFundsPage clickTransferFunds() {
		driver.findElement(transferFundsLink).click();
		return new TransferFundsPage(driver);
	}
	
//	//This is BillPayPage link method.
	public BillPayPage clickBillPayPage(){
		driver.findElement(billPayPageLink).click();
		return new BillPayPage(driver);
	}
}
