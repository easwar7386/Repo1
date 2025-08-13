package actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class Homepage {
	
	@FindBy(id="logoutLink")
	private WebElement logot;
	
	@FindBy(xpath="//div[text()='TASKS']")
	private WebElement Tasks;
	
    public Homepage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
    public void setlogot()
    {
    	//Reporter.log("LGout",true);
    	logot.click();
    }
    public void setTasks()
    {
    	Reporter.log("TaSK",true);
    	Tasks.click();
    }

}
