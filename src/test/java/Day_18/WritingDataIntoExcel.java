package Day_18;


import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataIntoExcel {

	public static void main(String[] args) throws IOException {
		
		 // Create a new workbook and sheet
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Data");

        // Row 1
        XSSFRow row1 = sheet.createRow(0);
        row1.createCell(0).setCellValue("Java");
        row1.createCell(1).setCellValue("17");
        row1.createCell(2).setCellValue("Automation");

        // Row 2
        XSSFRow row2 = sheet.createRow(1);
        row2.createCell(0).setCellValue("Python");
        row2.createCell(1).setCellValue("3");
        row2.createCell(2).setCellValue("Automation");

        // Row 3
        XSSFRow row3 = sheet.createRow(2);
        row3.createCell(0).setCellValue("C#");
        row3.createCell(1).setCellValue("5");
        row3.createCell(2).setCellValue("Automation");

        // Write data to file
        FileOutputStream fileOut = new FileOutputStream(System.getProperty("user.dir") + "\\testData\\myfile.xlsx");
        workbook.write(fileOut);

        // Close resources
        workbook.close();
        fileOut.close();

        System.out.println("File is created successfully!");
	}

}
