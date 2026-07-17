package com.bank.drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;
import com.bank.utils.ConfigReader;

public class DriverFactory {
	
	private static WebDriver driver;
	
	public static WebDriver getDriver() {
		String browser = ConfigReader.getProperty("browser");
		
		if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();	
			driver.manage().window().maximize();
			
			int implicitWait = Integer.parseInt(ConfigReader.getProperty("implicitWait"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		}
		return driver;
		
	}
	

	public static void quitDriver() {
		if(driver != null) {
			driver.quit();
			driver = null;
		}
		
	}
}
