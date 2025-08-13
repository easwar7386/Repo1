package Actitimecustomer;

import org.testng.Reporter;
import org.testng.annotations.Test;

import Actitimegeneric.ContentOfBaseClass;

public class TASKmodule extends ContentOfBaseClass  {
	
	@Test
	public void createcustomer()
	{
		Reporter.log("CreateTask",true);
	}
	
	@Test
	public void modifyCustomer()
	{
		Reporter.log("ModifyTask",true);
	}
	
	@Test
	public void deletecustomer()
	{
		Reporter.log("DeleteTask",true);
	}

}
