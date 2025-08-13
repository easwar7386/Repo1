package Actitimecustomer;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Actitimegeneric.ContentOfBaseClass;
import Actitimegeneric.FileLib;
import actitime.pom.Homepage;
import actitime.pom.Loginpage;
import actitime.pom.TaskListPage;
@Listeners(Actitimegeneric.Listeners.class)
public class CreateAccount extends ContentOfBaseClass{

	@Test
	public void testCreateCustomer() throws EncryptedDocumentException, IOException
	{
		FileLib fl=new FileLib();
		String Expected = fl.getexceldata("sheet1", 0, 2);
		String CD = fl.getexceldata("sheet1", 0, 3);

		Homepage h=new Homepage(driver);
		h.setTasks();

		TaskListPage t = new TaskListPage(driver);
		
		t.getAddnewbtn().click();
		t.getNewCbtn().click();
		t.getCustomernameTB().sendKeys(Expected);
		t.getCDTF().sendKeys(CD);
		t.getSelectCustomerDD().click();
		t.getCreateCustomer().click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(t.getCustomername(), Expected));
		String Actual = t.getCustomername().getText();
		
		Assert.assertEquals(Actual,Expected);
	}
}
