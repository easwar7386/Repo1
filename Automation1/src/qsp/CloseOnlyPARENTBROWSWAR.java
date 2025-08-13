package qsp;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseOnlyPARENTBROWSWAR {

	public static void main(String[] args) {

	 WebDriver driver=new ChromeDriver();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
	
	 String prnt=driver.getWindowHandle();
	 
	 Set<String> all = driver.getWindowHandles();
	 
	// driver.close();//CLose the Parent Browser (OR)
	 
	 for(String wh:all)
	 {
		 driver.switchTo().window(wh);
		 if(prnt.equals(wh))
		 {
			 driver.close();
		 }
	 }
	 
	}

}
