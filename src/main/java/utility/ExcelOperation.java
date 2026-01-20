package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelOperation {
		
	public static final Object[][] getData(String filePath, String sheetName) throws IOException{
		
		File file =new File(filePath);
		FileInputStream inputStream = new FileInputStream(file);
		Workbook wb = new XSSFWorkbook(inputStream);
		Sheet sheet1 = wb.getSheet(sheetName);
		int totalRows = sheet1.getLastRowNum();
		int totalCols =sheet1.getRow(0).getLastCellNum();
		
		Object[][] data = new Object[totalRows][totalCols];
		for(int rowIndex=0;rowIndex<totalRows;rowIndex++) {
			Row row=sheet1.getRow(rowIndex); 
			for(int colIndex=0;colIndex<totalCols;colIndex++) {
				Cell cell= row.getCell(colIndex);
				if(cell == null) {
					data[rowIndex][colIndex]= " ";
				}
				else {
					if(cell.getCellType() == CellType.STRING);
					data[rowIndex][colIndex] = cell.getStringCellValue();
					if(cell.getCellType() == CellType.NUMERIC);
					data[rowIndex][colIndex]= cell.getNumericCellValue();
				}	
			}	
		}	
		return data;
	}
}
