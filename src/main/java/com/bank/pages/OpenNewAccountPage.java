package com.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class OpenNewAccountPage {
		private WebDriver driver;
		
		private By accountTypeDropdown = By.id("type");
		private By fromAccountDropdwon = By.id("fromAccountId");
		private By clickAccountButton = By.xpath("//input[@type='button']");
		private By accountOpenendHeading = By.xpath("//h1[text()='Account Opened!']");
		
		public OpenNewAccountPage(WebDriver driver) {
			this.driver = driver;
		}
		
		public void selectAccountType(String AccountType) {
			WebElement accountType = driver.findElement(accountTypeDropdown);
			Select select = new Select(accountType);
			select.selectByVisibleText(AccountType);
		}
		
		public void selectFromAccount(String accountNumber) {
			WebElement fromAccount = driver.findElement(fromAccountDropdwon);
			Select select = new Select(fromAccount);
			select.selectByIndex(0);
		}
		
		public void clickNewAccountButton() {
			driver.findElement(clickAccountButton).click();
		}
		
		public void openNewAccount(String AccountType, String accountNumber) {
			selectAccountType(AccountType);
			selectFromAccount(accountNumber);
			clickNewAccountButton();
		}
		
		public boolean isAccountCreated() {
			return driver.findElement(accountOpenendHeading).isDisplayed();
		}
		
}
