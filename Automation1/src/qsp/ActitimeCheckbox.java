package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActitimeCheckbox {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost/login.do");
		boolean checkbox = driver.findElement(By.xpath("//input[@type='checkbox']")).isSelected();
		
		if(checkbox==true)
		{
			System.out.println("box is unchecked and pass");
		}
		else
		{
			System.out.println("box is checked and fail ");
		}
	}

}
