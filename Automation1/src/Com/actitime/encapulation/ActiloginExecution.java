package Com.actitime.encapulation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActiloginExecution {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost/login.do");
		
		ActitimeLogin al=new ActitimeLogin(driver);
		
		al.setlogin("admin","manager");
	}

}
