package qsp;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseAllWindowExpectParentWindow {

	public static void main(String[] args) {
     
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
		String prt = driver.getWindowHandle();
	     Set<String> all = driver.getWindowHandles();
	     for(String add:all)
	     {
	    	 driver.switchTo().window(add);
	    	 if(!(prt.equals(add)))
	    	 {
	    		 driver.close();
	    	 }
	     }
	}

}
