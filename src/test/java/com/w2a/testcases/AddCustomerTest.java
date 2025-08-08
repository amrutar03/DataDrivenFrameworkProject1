package com.w2a.testcases;


import java.util.Hashtable;

import org.openqa.selenium.Alert;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;

import org.testng.annotations.Test;

import com.w2a.base.TestBase;
import com.w2a.utilities.TestUtil;



public class AddCustomerTest extends TestBase{

	@Test(dataProviderClass=TestUtil.class,dataProvider="dp")
	public void add_Customer_test(Hashtable<String, String> data) throws InterruptedException
	{
		System.out.println("Running test with data: " + data);
		
		if(!data.get("runMode").equals("y"))
		{
			throw new SkipException("Skipping the test:as RunMode is data is No");
			
		}
		
		//System.out.println("Running test with data: " + data);
		click("addCustBtn_XPATH");
		type("firstName_CSS",data.get("FirstName"));
		type("lastName_XPATH",data.get("LastName"));
		type("pinCode_XPATH",data.get("Postcode"));
		click("addCBtn_XPATH");
		//System.out.println("Running test with data: " + data);
//		System.out.println("Running test with data: " + data);
//		System.out.println("FirstName: " + data.get("FirstName"));
//		System.out.println("LastName: " + data.get("LastName"));
//		System.out.println("Postcode: " + data.get("Postcode"));
//		System.out.println("AlertText: " + data.get("alertText"));
		  Thread.sleep(4000);
		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
		Assert.assertTrue(alert.getText().contains(data.get("alertText")));
		Thread.sleep(4000);
	    alert.accept();
	    Thread.sleep(4000);
	    //Assert.fail("Customer Not Added Suceesfully>>>>>");
	}

	}


