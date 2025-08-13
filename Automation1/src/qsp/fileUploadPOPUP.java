package qsp;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileUploadPOPUP {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui/fileUpload/drag?sublist=2");
		Thread.sleep(2000);
		File f=new File("./Document/Easwar7386.pdf");
		String abpath = f.getAbsolutePath();
		Thread.sleep(2000);
		driver.findElement(By.id("fileInput")).sendKeys(abpath);
		driver.quit();
	}

}
