package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableContent {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/easwa/OneDrive/Desktop/table%20.html");
		List<WebElement> content = driver.findElements(By.xpath("//td"));
		
		int count=content.size();
		System.out.println(count);
		
		for(WebElement e:content)
		{
			String tc = e.getText();
			System.out.println(tc);
		}
		driver.quit();
	}

}
