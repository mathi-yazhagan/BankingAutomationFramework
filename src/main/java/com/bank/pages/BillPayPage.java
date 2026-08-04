package com.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class BillPayPage {
		private WebDriver driver;
		
		private By payeeName = By.xpath("//input[@name='payee.name']");
		private By payeeAddress = By.xpath("//input[@name='payee.address.street']");
		private By payeeCity = By.xpath("//input[@name='payee.address.city']");
		private By payeeState = By.xpath("//input[@name='payee.address.state']");
		private By payeeZipCode = By.xpath("//input[@name='payee.address.zipCode']");
		private By payeePhone = By.xpath("//input[@name='payee.phoneNumber']");
		private By payeeAccount = By.xpath("//input[@name='payee.accountNumber']");
		private By payeeVerifyAccount = By.xpath("//input[@name='verifyAccount']");
		private By payeeAmount = By.xpath("//input[@name='amount']");
		private By fromAccountDropDown = By.xpath("//select[@name='fromAccountId']");
		private By sendPaymentButton = By.xpath("//input[@class='button']");
		
		public BillPayPage(WebDriver driver) {
			this.driver = driver;
		}
		
		public void enterPayeeName(String payeename) {
			driver.findElement(payeeName).sendKeys(payeename);
		}
		
		public void enterPayeeAddress(String payAddress) {
			driver.findElement(payeeAddress).sendKeys(payAddress);;
		}
		
		public void enterPayeeCity(String payCity) {
			driver.findElement(payeeCity).sendKeys(payCity);
		}
		
		public void enterPayeeState(String payState) {
			driver.findElement(payeeState).sendKeys(payState);
		}
		
		public void enterPayeeZipCode(String zipCode) {
			driver.findElement(payeeZipCode).sendKeys(zipCode);
		}
		
		public void enterPayeePhoneNumber(String payPhoneNumber) {
			driver.findElement(payeePhone).sendKeys(payPhoneNumber);
		}
		
		public void enterAccountNumber(String accountNumber) {
			driver.findElement(payeeAccount).sendKeys(accountNumber);
		}
		
		public void checkAccountNumber(String VerifyAccountNumber) {
			driver.findElement(payeeVerifyAccount).sendKeys(VerifyAccountNumber);
		}
		
		public void enterAmount(String amount) {
			driver.findElement(payeeAmount).sendKeys(amount);
		}
		
		public void selectAccountFrom(String fromaccount) {
			WebElement accountFrom = driver.findElement(fromAccountDropDown);
			Select select = new Select(accountFrom);
			select.selectByIndex(0);
		}
		
		public void clickSendTransferButton() {
			driver.findElement(sendPaymentButton).click();
		}
		
		public void billPay(String payeeName,
			                String payeeAddress,
			                String payeeCity,
			                String payeeState,
			                String zipCode,
			                String phoneNumber,
			                String accountNumber,
			                String verifyAccountNumber,
			                String amount,
			                String fromAccount) {

				enterPayeeName(payeeName);
				enterPayeeAddress(payeeAddress);
				enterPayeeCity(payeeCity);
				enterPayeeState(payeeState);
				enterPayeeZipCode(zipCode);
				enterPayeePhoneNumber(phoneNumber);
				enterAccountNumber(accountNumber);
				checkAccountNumber(verifyAccountNumber);
				enterAmount(amount);
				selectAccountFrom(fromAccount);
				clickSendTransferButton();
			}
}
