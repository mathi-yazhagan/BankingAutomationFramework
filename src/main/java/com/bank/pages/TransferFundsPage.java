package com.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import com.bank.pages.HomePage;

public class TransferFundsPage {
	private WebDriver driver;	
	
	private By transferFundsOption = By.xpath("//a[text()='Transfer Funds']");
	private By fundAmount = By.xpath("//input[@id='amount']");
	private By fromAccountDropDown = By.xpath("//select[@id='fromAccountId']");
	private By toAccountDropDown = By.xpath("//select[@id='toAccountId']");
	private By clickTransferButton = By.xpath("//input[@type='submit']");
	private By transferAmountSuccefull = By.xpath("//h1[text()='Transfer Complete!']");
	
	public TransferFundsPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickTransferFunds() {
		driver.findElement(transferFundsOption).click();
	}
	
	public void enterTransferAmount(String amount) {
		driver.findElement(fundAmount).sendKeys("500");
	}
	
	public void selectAccountFrom(String fromAccount) {
		WebElement fAccount = driver.findElement(fromAccountDropDown);
		Select select = new Select(fAccount);
		select.selectByIndex(0);
	}
	
	public void selectAccountTo(String toAccount) {
		WebElement tAccount = driver.findElement(toAccountDropDown);
		Select select = new Select(tAccount);
		select.selectByIndex(0);
	}
	
	public void clickTransferAmountButton() {
		driver.findElement(clickTransferButton).click();
	}
	
	public void transferFunds(String amount, String fromAccount, String toAccount) {
		enterTransferAmount(amount);
		selectAccountFrom(fromAccount);
		selectAccountTo(toAccount);
	}
	
	public boolean isAmountTransferred() {
		return driver.findElement(transferAmountSuccefull).isDisplayed();
	}
	
}
