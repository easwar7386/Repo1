package exceldatadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class readingMultipleExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream fis=new FileInputStream("./Excel\\testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int count=wb.getSheet("invalidlogin").getLastRowNum();
		
		for(int i=1;i<=count;i++)
		{
			String un=wb.getSheet("invalidlogin").getRow(i).getCell(i).getStringCellValue();
			String pwd=wb.getSheet("invalidlogin").getRow(i).getCell(i).getStringCellValue();
			System.out.println(un+" "+pwd);
		}
		//System.out.println(un+" "+pwd);
		
		
	}

}
