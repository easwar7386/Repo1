package qsp;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestAlertPOPUP {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[contains(text(),' OK & Cancel')]")).click();
		driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert a=driver.switchTo().alert();
		a.dismiss();
		
		boolean text = driver.findElement(By.id("demo")).isDisplayed();
		if(text)
		{
			System.out.println("yes, it is displayed");
		}
		else
		{
			System.out.println("it is not displayed");
		}
	
        driver.quit();		
	}

}
