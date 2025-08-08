package com.w2a.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.w2a.utilities.ExcelReader;
import com.w2a.utilities.ExtentManager;
import com.w2a.utilities.TestUtil;
import com.aventstack.extentreports.Status;
import java.util.logging.Level;

public class TestBase {

	public static WebDriver driver;
	public static Properties configprop = new Properties();
	public static Properties orprop = new Properties();
	public static FileInputStream fi;
	// public static Logger log = Logger.getLogger(TestBase.class);
	public static Logger log = Logger.getLogger(TestBase.class.getName());
	public static ExcelReader excel = new ExcelReader(
			System.getProperty("user.dir") + "\\src\\test\\resources\\Excel\\testdata1.xlsx");
	public static WebDriverWait wait;
	public static ExtentReports rep;
	public static ExtentTest test;
	public static Properties OR;

	@BeforeSuite
	public void setUp() throws IOException {
		try {
			rep = ExtentManager.getInstance();
		} catch (IOException e) {
			e.printStackTrace();
			log.error("Failed to initialize ExtentReports: " + e.getMessage());
		}
		OR = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/test/resources/properties/OR.properties");
		OR.load(fis);

		// Suppress Selenium INFO/WARNING logs (optional)
		Logger seleniumLogger = Logger.getLogger("org.openqa.selenium");
		seleniumLogger.setLevel(org.apache.log4j.Level.OFF); // Suppress INFO/WARNING logs if needed

		// PropertyConfigurator.configure(System.getProperty("user.dir")
		// +"\\src\\test\\resources\\properties\\log4j.properties");

		// Load Log4j properties
		String currentDate = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
		System.setProperty("current.date", currentDate);
		PropertyConfigurator.configure("src/test/resources/properties/log4j.properties");

		// Generate log messages for all levels
		log.debug("Config File Loaded");
		log.info("Info log example");
		log.trace("Trace log example");
		log.warn("Warning log example");
		log.error("Error log example");
		log.fatal("Fatal log example");
		if (driver == null) {

			try {
				fi = new FileInputStream(
						System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\Config.properties");
			} catch (FileNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			try {
				configprop.load(fi);
				log.debug("Config File Loaded");

			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			try {
				fi = new FileInputStream(
						System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\OR.properties");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				orprop.load(fi);
				log.debug("OR File Loaded");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		if (configprop.getProperty("browser").equals("chrome")) {
			System.setProperty("Webdriver.chrome.driver",
					System.getProperty("user.dir") + "\\src\\test\\resources\\Executable\\chromedriver.exe");
			driver = new ChromeDriver();
			log.debug("Chrome Launched");

		} else if (configprop.getProperty("browser").equals("ie")) {
			System.setProperty("Webdriver.ie.driver",
					System.getProperty("user.dir") + "\\src\\test\\resources\\Executable\\IEDriverServer.exe");
			driver = new InternetExplorerDriver();

		}

		driver.get(configprop.getProperty("testSiteurl"));
		log.debug("Navigated To::" + configprop.getProperty("testSiteurl"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}

	public void click(String locator) {
		if (locator.endsWith("_XPATH")) {
			driver.findElement(By.xpath(OR.getProperty(locator))).click();
		} else if (locator.endsWith("_CSS")) {
			driver.findElement(By.cssSelector(OR.getProperty(locator))).click();
		} else if (locator.endsWith("_ID")) {
			driver.findElement(By.id(OR.getProperty(locator))).click();
		}

		test.log(Status.INFO, "Clicking on::" + locator);
	}

	public void type(String locator, String value) {
		/*
		 * 
		 * if(locator.endsWith("_XPATH")) {
		 * driver.findElement(By.xpath(OR.getProperty(locator))).sendKeys(value); }else
		 * if(locator.endsWith("_CSS")) {
		 * driver.findElement(By.cssSelector(OR.getProperty(locator))).sendKeys(value);
		 * }else if(locator.endsWith("_ID")) {
		 * driver.findElement(By.id(OR.getProperty(locator))).sendKeys(value); }
		 * 
		 * 
		 * test.log(Status.INFO, "Typing in::" + locator + "entering value as::"+value);
		 * 
		 */
		
		if (locator.endsWith("_XPATH")) {
			driver.findElement(By.xpath(OR.getProperty(locator))).clear();
			driver.findElement(By.xpath(OR.getProperty(locator))).sendKeys(value);
		} else if (locator.endsWith("_CSS")) {
			driver.findElement(By.cssSelector(OR.getProperty(locator))).clear();
			driver.findElement(By.cssSelector(OR.getProperty(locator))).sendKeys(value);
		} else if (locator.endsWith("_ID")) {
			driver.findElement(By.id(OR.getProperty(locator))).clear();
			driver.findElement(By.id(OR.getProperty(locator))).sendKeys(value);
		}
		log.debug("Typing in element: " + locator + " entered value as: " + value);

		/*
		 * WebElement element = null;
		 * 
		 * if (locator.endsWith("_XPATH")) { element =
		 * driver.findElement(By.xpath(OR.getProperty(locator))); } else if
		 * (locator.endsWith("_CSS")) { element =
		 * driver.findElement(By.cssSelector(OR.getProperty(locator))); } else if
		 * (locator.endsWith("_ID")) { element =
		 * driver.findElement(By.id(OR.getProperty(locator))); }
		 * 
		 * if (element != null) { element.clear(); // clear existing text
		 * element.sendKeys(value); // send input test.log(Status.INFO, "Typing in::" +
		 * locator + " entering value as:: " + value); } else {
		 * log.error("Unable to locate element for locator: " + locator); }
		 */

	}

	public static void verifyEquals(String actual, String expected) throws IOException {
		try {
			Assert.assertEquals(actual, expected);

		} catch (Throwable t) {

			TestUtil.captureScrenshot();
			// ReportNg Report Here code
			Reporter.log("<br>" + "Verification failure ::" + t.getMessage() + "<br>");
			Reporter.log("<a target=\"_blank\" href='" + TestUtil.screenshotName + "'><img src='"
					+ TestUtil.screenshotName + "' height='200' width='200'/></a>");
			Reporter.log("<br>");
			Reporter.log("<br>");
			// Extent Report Code
			test.log(Status.FAIL, "Test Case Passed: " + "Verification FAILed with execption::" + t.getMessage());
			test.log(Status.FAIL, "Test Case Passed: " + test.addScreenCaptureFromPath(TestUtil.screenshotName));

		}
	}

	static WebElement dropdown;

	public void selectValue(String locator, String value) {
		if (locator.endsWith("_XPATH")) {
			dropdown = driver.findElement(By.xpath(OR.getProperty(locator)));
		} else if (locator.endsWith("_CSS")) {
			dropdown = driver.findElement(By.cssSelector(OR.getProperty(locator)));
		} else if (locator.endsWith("_ID")) {
			dropdown = driver.findElement(By.id(OR.getProperty(locator)));
		}

		Select select = new Select(dropdown);
		select.selectByVisibleText(value);

		test.log(Status.INFO, "Selecting From DropDown ::" + locator + " value as::" + value);
	}

	public boolean isElementPresent(By by) {
		try {
			driver.findElement(by);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	@AfterSuite
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
		log.debug("TEST Execution Completed.....");

		if (rep != null) {
			rep.flush(); // This is critical
		}
	}

}
