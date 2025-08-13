package qsp;

import org.openqa.selenium.WebDriver;


public class P1 {
	
	static void testA(WebDriver driver) throws InterruptedException
	{
		Thread.sleep(2000);
	   driver.get("https://www.googleMaps.com");
	   String tittle=driver.getTitle();
	   Thread.sleep(2000);
	   driver.navigate().back();
	   Thread.sleep(2000);
	   driver.navigate().forward();
	   Thread.sleep(2000);
	   driver.navigate().refresh();
	   Thread.sleep(2000);
	   System.out.println(tittle);
	   driver.quit();
	}

}
