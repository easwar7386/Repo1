package qsp;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class VtigerLOGINpageisdisplayed {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://www.vtiger.com/");
		
		WebElement login = driver.findElement(By.className("custom-login"));
		
		Actions a=new Actions(driver);
		a.doubleClick(login).perform();
		
         WebElement we = driver.findElement(By.id("com-form-login"));
		String tittle = driver.getTitle();
	
		String expt="Login - Vtiger";
		
		if(expt.equals(tittle))
		{
			System.out.println(tittle+" tittle is displayed");
		}
		else
		{
			System.out.println("tittle is not displayed");
		
		}
		driver.quit();
	
	}

}
