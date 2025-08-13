package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HiddenPOPUPQSP {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/hidden?sublist=0");
		driver.findElement(By.xpath("//button[text()='Add Customer']")).click();
	
	    Thread.sleep(1000);
		driver.findElement(By.id("customerName")).sendKeys("Easwar");
		Thread.sleep(1000);
		driver.findElement(By.id("customerEmail")).sendKeys("easwar068@gmail;com");
		Thread.sleep(1000);
		WebElement prod = driver.findElement(By.id("prod"));
		Select s=new Select(prod);
		Thread.sleep(1000);
		s.selectByIndex(0);
		Thread.sleep(1000);
		driver.findElement(By.id("message")).sendKeys("Hidden popup");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		driver.quit();

	}

}
