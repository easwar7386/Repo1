package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class verifyLoginbutton {

	public static void main(String[] args) {
	
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.instagram.com/");
   boolean login=driver.findElement(By.xpath("//button[contains(@class,'_aswu _asw_ _asx2']")).isEnabled();
   
   if(login)
   {
	   System.out.println("login button is disable and pass");
   }
   else {
	   System.out.println("login button is enable and fail");
	}

	}
	}
