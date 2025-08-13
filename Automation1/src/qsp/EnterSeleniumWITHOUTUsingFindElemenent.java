package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterSeleniumWITHOUTUsingFindElemenent {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.switchTo().activeElement().sendKeys("Selenium");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> all = driver.findElements(By.xpath("//span[contains(text(),'selenium')]"));
		String s="selenium rich foods";
		   //// int count=0;
		    
		    for(int i=0;i<all.size();i++)
		    {
		          	String text = all.get(i).getText();
		          //	System.out.println(text);
		          //	System.out.println(i);
		          	if(s.equalsIgnoreCase(text))
		          	{
		          		System.out.println(text);
		          		System.out.println(i);
		          	}
		    	
		    }
}
		    
}
