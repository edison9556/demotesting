package org.base;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;

public class BaseClass {
	
	public static WebDriver driver;
	
	
		
	
	public static String excelData(String fileLocation,String sheet,int row,int cell) throws IOException {
	
	File f=new File(fileLocation);
	FileInputStream fi=new FileInputStream(f);
	Workbook w=new XSSFWorkbook(fi);
	Sheet s=w.getSheet(sheet);
	Row r = s.getRow(row);
	Cell c = r.getCell(cell);
	
	int j = c.getCellType();
	
	String value="";
	
	if (j==1) {
		value=c.getStringCellValue();
	}
	else if (DateUtil.isCellDateFormatted(c)) {
		
		Date dateCellValue =c.getDateCellValue();
		SimpleDateFormat sd=new SimpleDateFormat("dd/mm/yyyy");
		System.out.println(sd);
		value =sd.format(dateCellValue);
	}
	else {
		double num=c.getNumericCellValue();
		long l=(long)num;
		value = String.valueOf(l);
		}
	
	return value;
}
	
	
	public static void time() {
		Date d=new Date();
		System.out.println(d);

	}
}