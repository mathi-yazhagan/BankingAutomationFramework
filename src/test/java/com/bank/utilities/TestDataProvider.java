package com.bank.utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;
import com.bank.utils.ExcelUtility;


public class TestDataProvider {
	 @DataProvider(name = "loginData")
	    public Object[][] getLoginData() throws IOException {

	        ExcelUtility excel = new ExcelUtility();

	        int rows = excel.getRowCount("Login");
	        int columns = excel.getColumnCount("Login");

	        Object[][] data = new Object[rows][columns];

	        for (int i = 1; i <= rows; i++) {
	            for (int j = 0; j < columns; j++) {
	                data[i - 1][j] = excel.getCellData("Login", i, j);
	            }
	        }
	        return data;
	}
}
