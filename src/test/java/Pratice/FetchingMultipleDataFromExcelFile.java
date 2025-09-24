package Pratice;

import java.util.List;

import genericutillity.ExcelUtility;

public class FetchingMultipleDataFromExcelFile {

	public static void main(String[] args) throws Exception {
//		FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\Desktop\\New Microsoft Office Excel Worksheet (3).xlsx");
//
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.getSheet("Animal");
//		System.out.println(sh.getLastRowNum());
//		DataFormatter df=new DataFormatter();
//		for(int i=0;i<=sh.getLastRowNum();i++)
//		{
//			Row r=sh.getRow(i);
//			//		System.out.println(r.getLastCellNum());
//			for(int j=0;j<r.getLastCellNum();j++)
//			{
//				Cell cell=r.getCell(j);
//				String value=df.formatCellValue(cell);
//				System.out.print(value+" ");
//
//			}
//			System.out.println();
	

//		}
	ExcelUtility eUtil=new ExcelUtility();
	List<String>datas=eUtil.getMultipleDataFromExcelFile("Animal",0,0);
	System.out.print(datas+" ");
	System.out.println();
	}



}


