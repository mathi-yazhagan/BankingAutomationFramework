package com.bank.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	private static final String FILE_PATH = "src/test/resources/TestData.xlsx";
	
	public String getCellData(String sheetName, int rowNumber, int columnNumber) throws IOException {
		 FileInputStream fis = new FileInputStream(FILE_PATH);

		    XSSFWorkbook workbook = new XSSFWorkbook(fis);

		    Sheet sheet = workbook.getSheet(sheetName);

		    Row row = sheet.getRow(rowNumber);

		    Cell cell = row.getCell(columnNumber);

		    String value = cell.toString();

		    workbook.close();
		    fis.close(); 
		    
		    return value;
		
	}
	 public int getRowCount(String sheetName) throws IOException {

	        FileInputStream fis = new FileInputStream(FILE_PATH);
	        XSSFWorkbook workbook = new XSSFWorkbook(fis);

	        Sheet sheet = workbook.getSheet(sheetName);

	        int rowCount = sheet.getLastRowNum();

	        workbook.close();
	        fis.close();

	        return rowCount;
	    }

	    public int getColumnCount(String sheetName) throws IOException {

	        FileInputStream fis = new FileInputStream(FILE_PATH);
	        XSSFWorkbook workbook = new XSSFWorkbook(fis);

	        Sheet sheet = workbook.getSheet(sheetName);
	        Row row = sheet.getRow(0);
	        
	        int columnCount = row.getLastCellNum();

	        workbook.close();
	        fis.close();

	        return columnCount;
	    
	}
}
