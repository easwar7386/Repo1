package actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage {
	
	@FindBy(xpath="//div[text()='Add New']")
	private WebElement  addnewbtn;
	
	@FindBy(xpath="//div[text()='+ New Customer']")
	private WebElement  newCbtn;
	
	@FindBy(xpath="//input[contains(@id,'customerLightBox_nameField')]")
	private WebElement  CustomernameTB;
	
	@FindBy(xpath="//textarea[contains(@id,'descriptionField')]")
	private WebElement CDTF;
	
	@FindBy(xpath="//button[contains(@id,'ext-gen23')]")
	private WebElement selectCustomerDD;
	
	@FindBy(xpath="//span[contains(text(),'Create Customer')]")
	private WebElement CreateCustomer;
	
	@FindBy(xpath="//div[@class='navigationLinks']/../div[2]")
	private WebElement customername;
	
	
	public TaskListPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}


	public WebElement getAddnewbtn() {
		return addnewbtn;
	}

	public WebElement getNewCbtn() {
		return newCbtn;
	}

	public WebElement getCustomernameTB() {
		return CustomernameTB;
	}

	public WebElement getCDTF() {
		return CDTF;
	}

	public WebElement getSelectCustomerDD() {
		return selectCustomerDD;
	}

	public WebElement getCreateCustomer() {
		return CreateCustomer;
	}

	public WebElement getCustomername() {
		return customername;
	}	
}
