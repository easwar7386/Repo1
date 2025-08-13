package qsp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintOnlyDuplicates {

			public static void main(String[] args) {

				WebDriver driver=new ChromeDriver();
				driver.get("file:///C:/Users/easwa/OneDrive/Desktop/MTR%20and%20SLV.html");
				WebElement mtr = driver.findElement(By.id("MTR"));

				Select s=new Select(mtr);
				List<WebElement> options = s.getOptions();

				List <String>OT=new ArrayList();	
				for(WebElement ot:options)

					OT.add(ot.getText());

				Collections.sort(OT);
				//System.out.println(OT);
				
				HashSet <String> present=new HashSet();
				HashSet <String> repeated=new HashSet();
				
				for(String o:OT)
			{
				if(!present.add(o))
				{
					repeated.add(o);
				}
			}			
				for(String s2:repeated)
					System.out.println(s2);
				
}
}
