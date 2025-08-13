package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class closeAlltheWindowsclickingGOOGLEandAPLLEinINDEED {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://secure.indeed.com/auth?hl=en&continue=%2Fsettings%2Faccount");
		driver.findElement(By.xpath("//span[text()=\"Continue with Google\"]")).click();
		
		driver.findElement(By.xpath("//span[text()=\"Continue with Apple\"]")).click();
		
		driver.quit();
	}

}
