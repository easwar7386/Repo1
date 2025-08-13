package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XandYAxisofLoginButton {

	public static void main(String[] args) {
      
		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost/login.do");
		int X = driver.findElement(By.id("loginButton")).getRect().getX();
		int Y = driver.findElement(By.id("loginButton")).getRect().getY();
		System.out.println("X axis of login button " + X);
		System.out.println("Y axis of login button " + Y);
		driver.quit();
		

	}

}
