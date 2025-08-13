package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllIphonesInFlipkart {

	public static void main(String[] args) throws InterruptedException {
       WebDriver driver=new ChromeDriver();
       driver.get("https://www.flipkart.com/");
       driver.findElement(By.name("q")).sendKeys("iphone 16 pro max",Keys.ENTER);
       Thread.sleep(2000);
       List<WebElement> tittle = driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone 16 Pro Max ')]"));
    List<WebElement> prices = driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone 16 Pro Max ')]/../../../../../../../div//a/div[2]/div[2]/div[1]/div[1]/div[contains(@class,'Nx9bqj _4b5DiR')]"));
       int count=tittle.size();
       System.out.println(count);
       
       for(int i=0;i<count;i++)
       {
    	  String p = prices.get(i).getText();
    	   String text = tittle.get(i).getText();
    	   System.out.println(text+" >>>>>>>>>>>> "+p);
       }
       driver.quit();
       
	}
      

}
