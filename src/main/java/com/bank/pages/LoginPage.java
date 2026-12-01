package com.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.bank.pages.HomePage;


public class LoginPage {
		
	private WebDriver driver;
	
	private By usernameField = By.xpath("//input[@name='username']");
    private By passwordField = By.xpath("//input[@name='password']");
    private By loginButton = By.xpath("//input[@value='Log In']");
    
    
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUsername(String username) {
		driver.findElement(usernameField).clear();
		driver.findElement(usernameField).sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(passwordField).clear();
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}

	public HomePage login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
		return new HomePage(driver); 
	}
}
