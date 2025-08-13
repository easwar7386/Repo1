package qsp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatonPOPUP {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://authorized:password001@testpages.herokuapp.com/styled/auth/basic-auth-results.html");
		driver.quit();
	}

}
