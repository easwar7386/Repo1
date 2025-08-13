package qsp;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RUNtimepolymorphism {
public	static WebDriver driver;

	public static void main(String[] args) {

		System.out.println("Enter a browser name");
		Scanner s=new Scanner(System.in);
		String browser=s.nextLine();
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			 driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			 driver=new EdgeDriver();
		}
		
		driver.get("https://www.flipkart.com/");
		 System.out.println(driver.getTitle());
		driver.quit();
		
	}

}
