package qsp;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintTittleofALLWindowsinINDEED {

		public static void main(String[] args) throws InterruptedException {

			WebDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://secure.indeed.com/auth?hl=en&continue=%2Fsettings%2Faccount");
			driver.findElement(By.xpath("//span[text()=\"Continue with Google\"]")).click();
			
			driver.findElement(By.xpath("//span[text()=\"Continue with Apple\"]")).click();
			
			Set<String> all = driver.getWindowHandles();
			
			for(String wh:all)
			{
				driver.switchTo().window(wh);
				Thread.sleep(2000);
				String tittle = driver.getTitle();
				System.out.println(tittle);
				  
			}
			driver.quit();
		}
	}

	
