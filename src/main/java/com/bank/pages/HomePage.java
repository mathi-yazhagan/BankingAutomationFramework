package com.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	private WebDriver driver;
	private By accountsOverviewHeading = By.xpath("//a[text()='Accounts Overview']");
	

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public boolean isLoginSuccessful() {
		return driver.findElement(accountsOverviewHeading).isDisplayed();
	}
}
