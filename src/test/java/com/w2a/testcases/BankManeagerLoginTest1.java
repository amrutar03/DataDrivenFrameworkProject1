package com.w2a.testcases;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.w2a.base.TestBase;

public class BankManeagerLoginTest1 extends TestBase {

	@Test
	public void bank_nmanager_login_Test1() throws InterruptedException, IOException {
		
		verifyEquals("abc", "Xyz");
		Thread.sleep(1000);
		log.debug("Inside LOGIN TEST .....");
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(orprop.getProperty("bmlBtn_XPATH"))));
//
//		((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
//		log.debug("Clicked using JavaScript Executor on Bank Manager Login button");
		//driver.findElement(By.xpath(orprop.getProperty("bmlBtn"))).click();
		click("bmlBtn_XPATH");
		
		Assert.assertTrue(isElementPresent(By.xpath(orprop.getProperty("addCustBtn_XPATH"))),
				"Login not SuccsessfullyNoSuchElement");

		log.debug(" LOGIN TEST Succesfully  .....");
		Reporter.log(" LOGIN TEST Succesfully  .....");
		
		//Assert.fail("Login Not  Suceesfully>>>>>");
	}
}