package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CareInsurenceRENEWCalenderPOPUP {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://www.careinsurance.com/rhicl/proposalcp/renew/index-care");
		driver.findElement(By.id("policynumber")).sendKeys("123");
		driver.findElement(By.id("dob")).click();
		WebElement month = driver.findElement(By.className("ui-datepicker-month"));
		
		Select m=new Select(month);
	    m.selectByValue("8");
	    
		Thread.sleep(3);
		WebElement year = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		
			    
				Thread.sleep(2);
    	Select y=new Select(year);
				y.selectByVisibleText("2000");
				
				Thread.sleep(2);
	     	driver.findElement(By.xpath("//a[text()=\"6\"]")).click();
		
	     	Thread.sleep(2);
		 driver.findElement(By.id("alternative_number")).sendKeys("6305231284");
		 driver.findElement(By.id("renew_policy_submit")).click();
		 boolean result = driver.findElement(By.id("policynumberError")).isDisplayed();
		 
		 if(result)
		 {
			 System.out.println("Error message is displayed");
		 }
		 else
		 {
			 System.out.println("Error message is not displayed");
		 }
		 
		 driver.quit();
		
	}

}
