package qsp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SearchSpecificOptionINMTRLISTBOX {

	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter a item");
	       String str=s1.nextLine();

		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/easwa/OneDrive/Desktop/MTR%20and%20SLV.html");
		WebElement mtr = driver.findElement(By.id("MTR"));

		Select s=new Select(mtr);
		List<WebElement> options = s.getOptions();
		  
		  int count=0;
		  for(WebElement ea:options)
		  {
			  String text = ea.getText();
			  if(str.equalsIgnoreCase(text))
			  {
				  count++;
			  }
		  }
		  
		  if(count==0)
		  {
			  System.out.println(str+ " no element is found");
		  }
		  else if(count>1)
		  {
			  System.out.println(str+" it has duplicate element");
		  }
		  else
		  {  
			  System.out.println(str+" it has duplicate element");
		  }	
	}
}
