package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MTRlastBefore {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/easwa/OneDrive/Desktop/MTR%20and%20SLV.html");
		
		WebElement mtr = driver.findElement(By.id("MTR"));
		
		  Select s=new Select(mtr);
		  List<WebElement> lb = s.getOptions();
		  
		 if(lb.size()>=2)
		 {
			 int last = lb.size()-2;
			 
			 s.selectByIndex(last);
			// System.out.println(last);
		 }
		driver.quit();
		
	}

}
