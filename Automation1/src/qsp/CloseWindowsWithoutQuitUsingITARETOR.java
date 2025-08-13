package qsp;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseWindowsWithoutQuitUsingITARETOR {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://localhost/login.do");
	
		driver.findElement(By.linkText("actiTIME Inc.")).click();
		Thread.sleep(2000);
		Set<String> wh = driver.getWindowHandles();
		
		Iterator<String> i=wh.iterator();
		
		 while(i.hasNext())
		 { 
			 String handles = i.next();
			
			 driver.switchTo().window(handles);
			 
			 Thread.sleep(2000);
			 driver.close();
			
		 }
	}

}
