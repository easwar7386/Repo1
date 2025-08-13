package actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CheckboxEXE {
	
	@Test
	public void selectcheckbox() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		
		 AllCheckbox cb=new  AllCheckbox(driver);
		 cb.checkbox();
	}

}
