package qsp;

import java.util.List;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintMTRWithOutDuplicates {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/easwa/OneDrive/Desktop/MTR%20and%20SLV.html");
		WebElement mtr = driver.findElement(By.id("MTR"));

		Select s=new Select(mtr);
		List<WebElement> options = s.getOptions();

		TreeSet <String> op=new TreeSet();
		for(WebElement o:options)
			op.add(o.getText());
		
		for(String s1:op)
		{
			System.out.println(s1);
		}
			
		  
	}

}
