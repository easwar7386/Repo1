package Com.actitime.encapulation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ActitimeLogin {
	
	 WebElement Unbx;
	 WebElement pwbx;
	 WebElement lgbtn;
	
	ActitimeLogin(WebDriver driver)
	{
		Unbx=driver.findElement(By.id("username"));
		pwbx=driver.findElement(By.name("pwd"));
		lgbtn=driver.findElement(By.xpath("//div[.='Login ']"));
	}

	public void setlogin(String un,String pwd)
	{
		Unbx.sendKeys(un);
		pwbx.sendKeys(pwd);
		lgbtn.click();
	}
	
}
