package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scroll500pixelsINDEXP {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://indianexpress.com/");
		WebElement we = driver.findElement(By.xpath("(//div[text()='UPSC'])[2]"));
		Actions a=new Actions(driver);
		a.scrollByAmount(0,5000).perform();
		//a.scrollToElement(we).perform();
		
	}

}
