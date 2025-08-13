package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintIPHONESuggestionsInFlipkartt {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone");
		Thread.sleep(2000);
		List<WebElement> iphones = driver.findElements(By.xpath("//li[@class='_3D0G9a']"));
		Thread.sleep(3000);
		int count=iphones.size();
		System.out.println(count);
		for(int i=0;i<count;i++)
		{
			String text = iphones.get(i).getText();
			System.out.println(text);
		}
		
		iphones.get(0).click(); 
		driver.quit();
	}

}
