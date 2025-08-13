package actitime.pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AllCheckbox {

	@FindBy(xpath="//p[text()='UI Testing Concepts']")
	private WebElement uitesting;
	
	@FindBy(xpath="//section[text()='Check Box']")
	private WebElement checkbox;

	@FindBy(xpath="//input[@type='checkbox']")
	private List<WebElement> allcheckboxes;
	
	public AllCheckbox(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public void checkbox() throws InterruptedException
	{
		uitesting.click();
		Thread.sleep(2000);
		checkbox.click();
		Thread.sleep(2000);
		for(WebElement ckbx:allcheckboxes)
		{
			ckbx.click();
		}
	}
}
