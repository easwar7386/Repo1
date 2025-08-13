package actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Actitimegeneric.ContentOfBaseClass;

public class Loginpage extends ContentOfBaseClass{

	@FindBy(id="username")
	private WebElement untf;
	
	@FindBy(name="pwd")
	private WebElement pwtf;
	
	@FindBy(id="loginButton")
	private WebElement lnbtn;
	
	public Loginpage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void setLogin(String un,String pwd)
	{
		untf.sendKeys(un);
		pwtf.sendKeys(pwd);
		lnbtn.click();
	}
}
