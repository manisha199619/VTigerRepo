package Pratice;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericutillity.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws Exception {
//		FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\Desktop\\New Microsoft Office Excel Worksheet (3).xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.createSheet("bird");
//		Row r=sh.createRow(1);
//		Cell cell=r.createCell(2);
//		cell.setCellValue("pigeon");
//		Row r1=sh.getRow(1);
//		Cell cell1=r1.createCell(4);
//		cell1.setCellValue("owl");
//		FileOutputStream fos=new FileOutputStream("C:\\Users\\Admin\\Desktop\\New Microsoft Office Excel Worksheet (3).xlsx");
//		wb.write(fos);
		ExcelUtility eUtil=new ExcelUtility();
		eUtil.writeDataToExcelFile("Bird", 6, 5, "crow");

	}
	
}
