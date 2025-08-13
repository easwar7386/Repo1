package qsp;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class PIBALL4 {

	public static void main(String[] args) throws InterruptedException {

		
		ChromeOptions op=new ChromeOptions();
		op.addArguments("--disable-notifications");
		
		WebDriver driver=new ChromeDriver(op);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.pib.gov.in/indexd.aspx");
		
		 Alert a = driver.switchTo().alert();
		 a.accept();
		 
		 WebElement goi = driver.findElement(By.xpath("//h4[text()='GOI Links']"));
		 
		 Actions ac=new Actions(driver);
		 ac.scrollToElement(goi).perform();
		 
		  driver.findElement(By.linkText("Ministry of Defence")).click();
		  Thread.sleep (3000);
		  
		// Alert a1= driver.switchTo().alert();
			 a.accept();
			 
		 Set<String> allwh = driver.getWindowHandles();
		 
		 Iterator<String> i=allwh.iterator();
		 
		 String prt = i.next();
		 String ch=i.next();

		 driver.switchTo().window(ch);
		 Thread.sleep(2000);
		
		 String tittle = driver.getTitle();
		 System.out.println(tittle);
	       	 
		
	}

	
	}
