package Pratice;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericutillity.ExcelUtility;


public class FetchingDataFromExcel {

	public static void main(String[] args)throws Exception {
		FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\Desktop\\New Microsoft Office Excel Worksheet (3).xlsx");
	
		Workbook wb = WorkbookFactory.create(fis);
//		String value = wb.getSheet("Animal").getRow(1).getCell(1).getStringCellValue(); 
//		System.out.println(value);
//		String value1=wb.getSheet("Animal").getRow(3).getCell(0).getStringCellValue();
//		System.out.println(value1);
		//XSSFWorkboo wb=new XSSFWorkbook(fis);
//		XSSFSheet sh=wb.getSheet("Animal");
//		XSSFRow rw=sh.getRow(1);
//		XSSFCell cl=rw.getCell(1);
//		String value=cl.getStringCellValue();
//		String value1=new XXSFWorkbook(fis).getSheet("Animal").getRow(3).getCell(0).getStringCellValue();
//		Cell cell = wb.getSheet("Animal").getRow(1).getCell(1); 
//		DataFormatter df=new DataFormatter() ;
//		String value=df.formatCellValue(cell);
//		System.out.println(value);
		ExcelUtility eUtil=new ExcelUtility();
		String value=eUtil.getDataFromExcelFile("Animal", 1, 3);
		System.out.println(value);
		String value1=eUtil.getDataFromExcelFile("Fish", 1, 0);
		System.out.println(value1);
		
	}

}
