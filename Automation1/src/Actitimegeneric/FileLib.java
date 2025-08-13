package Actitimegeneric;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class FileLib{

	public String getpropartydata(String key) throws IOException
	{

		FileInputStream fis=new FileInputStream("./src/data/commandata.Property");
        
		Properties p=new Properties();
		p.load(fis);

		String data = p.getProperty(key);
		return data;
	}


public String getexceldata(String sheetname, int row, int com) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream("./src/data/testdata.xlsx");
	
	Workbook wb = WorkbookFactory.create(fis);
	String data = wb.getSheet(sheetname).getRow(row).getCell(com).getStringCellValue();
	return data;	
}

public void setexceldata(String sheetname, int row, int com, String data) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream(".src/data/testdata.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	 wb.getSheet(sheetname).getRow(row).getCell(com).setCellValue(data);
	
	FileOutputStream fos=new FileOutputStream(".src/data/testdata.xlsx");
	wb.write(fos);
	
}
}

