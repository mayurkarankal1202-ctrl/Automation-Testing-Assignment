package com.saucedemo.utils.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtils {


        // Reads a sheet and returns Object[][] for TestNG DataProvider
        public static Object[][] readExcel(String filePath, String sheetName) {
            try (FileInputStream fis = new FileInputStream(filePath);
                 Workbook workbook = new XSSFWorkbook(fis)) {

                Sheet sheet = workbook.getSheet(sheetName);
                int rows = sheet.getPhysicalNumberOfRows();
                int cols = sheet.getRow(0).getLastCellNum();

                Object[][] data = new Object[rows - 1][cols];
                for (int i = 1; i < rows; i++) {
                    Row row = sheet.getRow(i);
                    for (int j = 0; j < cols; j++) {
                        Cell cell = row.getCell(j);
                        data[i - 1][j] = cell == null ? "" : cell.toString();
                    }
                }
                return data;
            } catch (Exception e) {
                e.printStackTrace();
                return new Object[0][0];
            }
        }
    }


