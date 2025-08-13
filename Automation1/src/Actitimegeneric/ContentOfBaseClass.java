package Actitimegeneric;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import actitime.pom.Homepage;
import actitime.pom.Loginpage;

public class ContentOfBaseClass {

	public  WebDriver driver;
	
	@BeforeTest
	public void openBrowser()
	{
		Reporter.log("openBrowser",true);
		 
		driver=new ChromeDriver();
	}
	
	@AfterTest
	public void closeBrowser()
	{
		Reporter.log("closeBrowser",true);
		driver.quit();
	}
	
	@BeforeMethod
	public void login() throws IOException
	{
		Reporter.log("login",true);
		
		FileLib f=new FileLib();
		String  url = f.getpropartydata("url");
		String un=f.getpropartydata("username");
		String pwd=f.getpropartydata("password");
		//System.out.println(url);
		
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Loginpage lp=new Loginpage(driver);
		lp.setLogin(un,pwd);
	}
	
	@AfterMethod
	public void logout()
	{
		Reporter.log("logout",true);
		
		Homepage h=new Homepage(driver);
		h.setlogot();
	}
}
