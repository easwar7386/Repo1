package qsp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAddressofWINDOWSinINDEED {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://secure.indeed.com/auth?hl=en&continue=%2Fsettings%2Faccount");
		driver.findElement(By.xpath("//span[text()=\"Continue with Google\"]")).click();
		driver.findElement(By.xpath("//span[text()=\"Continue with Apple\"]")).click();
		
		Set<String> all = driver.getWindowHandles();
		
		for(String wh:all)
		{
			driver.switchTo().window(wh);
			System.out.println(wh);
			
		}
		
		driver.quit();
	}
	

}
