package Actitimecustomer;

import java.net.ContentHandler;

import org.testng.Reporter;
import org.testng.annotations.Test;

import Actitimegeneric.ContentOfBaseClass;

public class modificationcustomer extends ContentOfBaseClass {

	
	@Test
	public void createcustomer()
	{
		Reporter.log("CreateAccount",true);
	}
	
	@Test
	public void modifyCustomer()
	{
		Reporter.log("ModifyAccount",true);
	}
	
	@Test
	public void deletecustomer()
	{
		Reporter.log("DeleteAccount",true);
	}
	
}
