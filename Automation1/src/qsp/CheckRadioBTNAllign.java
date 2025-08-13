package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckRadioBTNAllign {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[contains(@class,'_42ft _4jy0 _6lti')]")).click();
		Thread.sleep(2000);
		int Y1 = driver.findElement(By.xpath("(//input[@id='sex'])[1]")).getLocation().getY();
	//	Thread.sleep(2000);
		int Y2 = driver.findElement(By.xpath("(//input[@id='sex'])[2]")).getLocation().getY();
		//Thread.sleep(2000);
		int Y3 = driver.findElement(By.xpath("(//input[@id='sex'])[3]")).getLocation().getY();
		
		if(Y1==Y2 && Y2==Y3)
		{
			System.out.println("radio buttons are properly allined and pass");
		}
		else
		{
			System.out.println("radio buttons are not properly allined and fail");
		}
		driver.quit();
		
	}

}
