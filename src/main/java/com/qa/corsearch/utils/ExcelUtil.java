package com.qa.corsearch.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {
	
	public static final String TEST_DATA_SHEET_PATH="./src/test/resources/testdata/QACredential.xlsx";
	
	public static Workbook wb;
	public static Sheet sheet;
	
	public static void getTestData(String sheetName)
	{
		try {
			FileInputStream ip=new FileInputStream(TEST_DATA_SHEET_PATH);
			
			wb=WorkbookFactory.create(ip);
			
			wb.getSheet(sheetName);
			
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
