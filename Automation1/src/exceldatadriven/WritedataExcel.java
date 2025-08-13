package exceldatadriven;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritedataExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream fis=new FileInputStream("./data\\testdata.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		
		wb.getSheet("Sheet1").getRow(1).getCell(2).setCellValue("Skipped");
		
		FileOutputStream fos=new FileOutputStream("./data\\testdata.xlsx");
		wb.write(fos);
	}

}

