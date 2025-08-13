package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectIdlyVODADosaAndDeselect {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver =new ChromeDriver();
		driver.get("file:///C:/Users/easwa/OneDrive/Desktop/MTR%20and%20SLV.html");
		WebElement MtrlistBox = driver.findElement(By.id("MTR"));

		Select s=new Select(MtrlistBox);
		s.selectByIndex(0);
		s.selectByValue("v");
		s.selectByVisibleText("poori");
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>");
		
		Thread.sleep(2000);
		String text = s.getFirstSelectedOption().getText();
		//System.out.println(text);
		Thread.sleep(2000);
	
		List<WebElement> all = s.getAllSelectedOptions();
		for(WebElement e:all)
		{
			System.out.println(e.getText());
			}
		
	//	s.deselectAll();
		driver.quit();
	}


}
