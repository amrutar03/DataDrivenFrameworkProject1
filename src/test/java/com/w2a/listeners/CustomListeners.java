package com.w2a.listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.SkipException;

import com.aventstack.extentreports.Status;
import com.w2a.base.TestBase;
import com.w2a.utilities.TestUtil;

public class CustomListeners extends TestBase implements ITestListener{

	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		test = rep.createTest(result.getName().toUpperCase());
		//runmode code
		
//		if(!TestUtil.isTestRunnable(result.getName(), excel))
//	        throw new SkipException("Skipping the test"+result.getName().toUpperCase()+" as Runmode No::");
	}

	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		
        test.log(Status.PASS, "Test Case Passed: " + result.getName().toUpperCase());
       // rep.endTest(test);
      //  rep.flush();
       
         
		
	}

	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		
		System.setProperty("org.uncommons.reportng.escape-output", "false");
		try {
			TestUtil.captureScrenshot();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 test.log(Status.FAIL, "Test Case Passed: " + result.getName().toUpperCase()+"FAILed with execption::"+ result.getThrowable());
		 test.log(Status.PASS, "Test Case Passed: "+ test.addScreenCaptureFromPath(TestUtil.screenshotName));
		 
		 
		Reporter.log("Click to Link Capturing Screenshot for Failed Test Cases");
		Reporter.log("<a target=\"_blank\" href="+TestUtil.screenshotName+">ScreenShot</a>");
        Reporter.log("<br>");
       // Reporter.log("<a target=\"_blank\" href="+TestUtil.screenshotName+"><img src=\"+TestUtil.screenshotName+\" height=200 width=200></img></a>");
        Reporter.log("<a target=\"_blank\" href='" + TestUtil.screenshotName + "'><img src='" + TestUtil.screenshotName + "' height='200' width='200'/></a>"); 
        //rep.flush();
        
	
	}

	public void onTestSkipped(ITestResult result) {
		
		test.log(Status.SKIP, "Test Case SKipped: " + result.getName().toUpperCase());
	     
//		Throwable skipReason = result.getThrowable();
//        if (skipReason != null) {
//            test.log(Status.SKIP, "Test SKIPPED: " + result.getName().toUpperCase());
//            test.skip(skipReason);
//        } else {
//            test.log(Status.SKIP, "Test SKIPPED: " + result.getName().toUpperCase() + " (No reason given)");
//        }
//
//        Reporter.log("Test Skipped: " + result.getName());
//        if (skipReason != null) {
//            Reporter.log("Reason: " + skipReason.getMessage());
//        }
			
			
			
			
			
			}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	

}
