package com.maples.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileReading {
    // Method to read data from an Excel file
    public static String[][] excelFileReading(String path, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

        String[][] obj = new String[rowCount][colCount];
        DataFormatter dataFormatter = new DataFormatter();
        // Loop to read data from each row and column
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                obj[i][j] = dataFormatter.formatCellValue(sheet.getRow(i).getCell(j));
            }
        }
        workbook.close();
        file.close();
        return obj;
    }
}
