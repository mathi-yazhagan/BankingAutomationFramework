package com.bank.base;

import org.openqa.selenium.WebDriver;
import com.bank.drivers.DriverFactory;
import com.bank.utils.ConfigReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {
		
	protected WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = DriverFactory.getDriver();
		driver.get(ConfigReader.getProperty("url"));
	}
	
//	@AfterMethod
//	public void tearDown() {
//		DriverFactory.quitDriver();
//	}
//	
}
