package qsp;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClickonLogout {

	public static void main(String[] args) {

		
		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost/login.do");
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");	
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		
		int i=0;
		
		driver.findElement(By.id("logoutLink")).click();
}
}
