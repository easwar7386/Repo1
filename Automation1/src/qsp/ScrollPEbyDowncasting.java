package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ScrollPEbyDowncasting {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://indianexpress.com/");
		int y= driver.findElement(By.xpath("(//div[text()='UPSC'])[2]")).getLocation().getY();
		
		RemoteWebDriver r=(RemoteWebDriver) driver;
		r.executeScript("window.scrollBy(0,"+y+")");
	}

	}

