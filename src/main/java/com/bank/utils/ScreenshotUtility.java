package com.bank.utils;

import java.io.IOException;
import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtility {
		
	private WebDriver driver;

    public ScreenshotUtility(WebDriver driver) {
        this.driver = driver;
    }
    
    public void captureScreenshot(String testName) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        File destination = new File("screenshots/" + testName + ".png");

        FileUtils.copyFile(source, destination);
    }
}
