package com.w2a.testcases;


import java.util.Hashtable;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.w2a.base.TestBase;
import com.w2a.utilities.TestUtil;

public class OpenAccountTest extends TestBase{

	@Test(dataProviderClass=TestUtil.class,dataProvider="dp")
	public void open_account_test(Hashtable<String, String> data) throws InterruptedException
	{
		
		if (!TestUtil.isTestRunnable("open_account_test", excel)) 
		{
			throw new SkipException("Skipping the test: OPENACCOUNTTEST as Runmode is NO");
		}
		
		
		
		
		click("openaccount_XPATH");
		selectValue("customer_XPATH",data.get("customer"));
		selectValue("currency_XPATH",data.get("currency"));
		click("process_XPATH");
		Thread.sleep(3000);
		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
	
	
		
		Thread.sleep(2000);
	    alert.accept();
		
	}

	}
