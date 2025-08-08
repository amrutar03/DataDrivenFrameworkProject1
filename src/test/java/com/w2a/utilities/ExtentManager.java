package com.w2a.utilities;

import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static ExtentReports extent;
	 
	public static ExtentReports getInstance() throws IOException 
	{
		if(extent==null)
		{
		
			/*//extent=new ExtentReports(System.getProperty("user.dir")+"\\target\\surefire-reports\\html\\ExtentReport.html",true,DisplayOrder.OLDEST_FIRST);			
			
			 String reportPath = System.getProperty("user.dir") + "/target/surefire-reports/html/ExtentReport.html";
             
			 
	            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
	         // Load configuration file
	            try {
					sparkReporter.loadXMLConfig(new File ( System.getProperty("user.dir") + "/src/test/resources/extentconfig/ReportsConfig.xml"));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	            
	            extent = new ExtentReports();
	            extent.attachReporter(sparkReporter);			
		}
		return extent;
		*/
			
			String reportPath = System.getProperty("user.dir") + "/target/surefire-reports/html/ExtentReport.html";
	        String configPath = System.getProperty("user.dir") + "/src/test/resources/extentconfig/ReportsConfig.xml";

	        System.out.println("Report Path: " + reportPath);
	        System.out.println("Config Path: " + configPath);

	        File configFile = new File(configPath);
	        if (!configFile.exists()) {
	            throw new IOException("Config file not found at: " + configPath);
	        }

	        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
	        sparkReporter.loadXMLConfig(configFile);

	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);
	    }
	    return extent;

	}

}
