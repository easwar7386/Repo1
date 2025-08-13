package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;


public class QspdrDROPandDOWN {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		driver.findElement(By.xpath("//a[text()='Drag Multiple']")).click();
		 WebElement lco= driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		  WebElement lch = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		 WebElement ldesg = driver.findElement(By.xpath("//div[contains(@id,'dropZone2')]"));
		 WebElement mc = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		 WebElement mch = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		 WebElement mdesg = driver.findElement(By.xpath("//div[contains(@id,'dropZone1')]"));
		 
		 List<WebElement> drag = driver.findElements(By.xpath("//div[@draggable='true']"));
		 for(WebElement d:drag)
		 {
			 String text = d.getText();
		 }
		 
		Actions a=new Actions(driver);	
	}

}
