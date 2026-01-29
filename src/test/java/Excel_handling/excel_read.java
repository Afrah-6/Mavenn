package Excel_handling;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excel_read {
	@SuppressWarnings("resource")
	public static void main(String args[]) throws IOException {
		String prjpath= System.getProperty("user.dir");
		XSSFWorkbook workbook= new XSSFWorkbook(prjpath+
				"/home/labuser/eclipse-workspace/maven_sample/excel/SHEEt-EXCEL.xlsx");
		XSSFSheet sheet=workbook.getSheet(prjpath);
		int x= sheet.getPhysicalNumberOfRows();
		
		System.out.println(x);
		System.out.println(sheet.getRow(1).getCell(1).getStringCellValue());
		
	
	}

}
