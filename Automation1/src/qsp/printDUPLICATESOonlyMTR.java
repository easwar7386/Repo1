package qsp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class printDUPLICATESOonlyMTR {

	public static void main(String[] args) {

		WebDriver driver =new ChromeDriver();
		driver.get("file:///C:/Users/easwa/OneDrive/Desktop/MTR%20and%20SLV.html");
		WebElement MtrlistBox = driver.findElement(By.id("MTR"));

		Select s=new Select(MtrlistBox);
		
        Set <String>ea=new TreeSet();
        
		List<WebElement> text = s.getOptions();
		for(WebElement e:text)
		{
			String a=e.getText();
			if(ea.add(a)==false)
			{
				System.out.println(a);
			}
		}
		
	}

}
