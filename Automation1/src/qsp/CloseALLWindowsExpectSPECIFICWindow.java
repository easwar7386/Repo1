package qsp;

import java.time.Duration;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseALLWindowsExpectSPECIFICWindow {

	public static void main(String[] args) {

		System.out.println("Enter tittle not to be closed");
		Scanner s=new Scanner(System.in);
		String w=s.nextLine();
		
		 WebDriver driver=new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
		 
		 Set<String> all = driver.getWindowHandles();
				 
				 for(String wh:all)
				 {
					 driver.switchTo().window(wh);
					 String tittle=driver.getTitle();
					 if(!(w.equals(tittle)))
					 {
						 driver.close();
					 }
			     }	
	}
	}
