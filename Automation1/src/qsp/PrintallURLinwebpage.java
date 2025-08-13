package qsp;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintallURLinwebpage {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver() ;
		driver.get("https://www.flipkart.com/");
		List<WebElement> allinks = driver.findElements(By.xpath("//a"));
		
		for(WebElement link:allinks)
		{
			
			String url = link.getAttribute("href");
			System.out.println(url);
		}
		driver.quit();
	}

}
