package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BBCMustWatchHeadlines {

	public static void main(String[] args) {

      WebDriver driver=new ChromeDriver();
      driver.get("https://www.bbc.com/");
      driver.findElement(By.xpath("//h2[text()='Must watch']"));
      List<WebElement> headings = driver.findElements(By.xpath("//h2[text()='Must watch']/../../../../div[2]//h2"));
       int count =headings.size();
       
       for(WebElement h:headings)
       {
    	   String text = h.getText();
    	   System.out.println(text+" >>>>"+count);
       }
       driver.quit();
	}  

}
