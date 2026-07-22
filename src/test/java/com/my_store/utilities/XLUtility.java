package com.my_store.utilities;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.*;


public class XLUtility {

    public static FileInputStream inputStream;
    public static XSSFWorkbook workbook;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;
    public static String getCellValue(String FileName, String sheetName, int rowNum, int cellNum) {
    	 try {

             inputStream = new FileInputStream(FileName);
             workbook = new XSSFWorkbook(inputStream);

             sheet = workbook.getSheet(sheetName);
             row = sheet.getRow(rowNum);
             cell = workbook.getSheet(sheetName).getRow(rowNum).getCell(cellNum);
             workbook.close();
             return cell.getStringCellValue();
    	 }
             catch (Exception e)
    	 {
            	 return "";
            			 }
    	 }
    public static int getRowCount(String fileName, String sheetName) {

        try {

            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);

            sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getLastRowNum()+1;

            workbook.close();
            inputStream.close();

            return rowCount;

        } catch (Exception e) {

            return 0;
        }
    }
    public static int getColumnCount(String fileName, String sheetName, int rowNum) {

        try {

            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);

            sheet = workbook.getSheet(sheetName);
            row = sheet.getRow(rowNum);

            int columnCount = row.getLastCellNum();

            workbook.close();
            inputStream.close();

            return columnCount;

        } catch (Exception e) {

            return 0;
        }
    }
    }


