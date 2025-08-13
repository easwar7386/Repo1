package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectCHECKBOXindemoapp {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		Actions a=new Actions(driver);
		
	   for(WebElement chb:checkbox)
		{
			a.moveToElement(chb).click(chb).release(chb).perform();
		
		}
	   driver.quit();
	}
	
}
 