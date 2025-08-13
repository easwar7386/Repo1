package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FSandFTforForgotpasswordFB {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		String fs = driver.findElement(By.xpath("//a[text()='Forgotten password?']")).getCssValue("font-size");
		String ft = driver.findElement(By.xpath("//a[text()='Forgotten password?']")).getCssValue("font-family");
		
       System.out.println("Font Size of the forgotten password: "+fs);
       System.out.println("Font type of the Forgotten password: "+ft);
       driver.quit();
	}

}
