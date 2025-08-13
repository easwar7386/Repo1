package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HeightAndWithofUNPWD {

	public static void main(String[] args) {

    WebDriver driver=new ChromeDriver();
    driver.get("http://localhost/login.do");
	int h1 = driver.findElement(By.id("username")).getSize().getHeight();
	int w1=driver.findElement(By.id("username")).getSize().getWidth();
	
	int h2=driver.findElement(By.name("pwd")).getRect().getHeight();
	int w2=driver.findElement(By.name("pwd")).getRect().getWidth();
	
	if(h1==h2 && w1==w2)
	{
		System.out.println("UserName and password aliegnment is equal and pass");
	}
	else
	{
		System.out.println("UserName and password aliegnment is not equal and fail");
	}
	 driver.quit();
	}

}
