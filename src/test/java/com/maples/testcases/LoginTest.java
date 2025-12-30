package com.maples.testcases;
import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.maples.base.ExtentReportsListener;
import com.maples.base.ReusableFunctions;
import com.maples.pom.LoginPom;
import com.maples.utilities.ExcelFileReading;
@Listeners(com.maples.base.ExtentReportsListener.class)
public class LoginTest {
	public WebDriver driver;
	public ReusableFunctions rf;
	public LoginPom login;
	public WebDriverWait wait;
    private ExtentReportsListener extent;
    /**
     * Initializes the browser and necessary objects before executing the tests in the "run" group.
     */
	@BeforeClass(groups ={"valid","invalid","run"})
	public void openBrowser() {
		driver = ReusableFunctions.invokeBrowser();
		rf = new ReusableFunctions(driver);
		login = new LoginPom(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	/**
     * Method executed before each test method.
     * It opens the website by fetching the URL from properties, then asserts that the current URL matches the expected URL.
     */
	
	@BeforeMethod(alwaysRun = true)
	public void openSite() {
		rf.openWebsite("url");
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
        assertEquals(driver.getTitle(), "Buy Frozen Food Online: Order Heat & Eat Fresh Vegetarian, Chicken & Meat Products - Maples Food");
	}
	
	
	/**
	 * Retrieves test data from an Excel file named "login.xlsx" located in the "Testdata" directory.
	 * The data is fetched from the sheet named "Sheet1".
	 *
	 * @return a two-dimensional array containing the test data
	 * @throws IOException if there is an error reading the Excel file
	 */
	
	@DataProvider(name = "testdata1")
	public String[][] getExcelDatavalid() throws IOException
	{
		String path = System.getProperty("user.dir")+"\\Testdata\\login.xlsx";
		String sheetName = "Sheet1";
		return ExcelFileReading.excelFileReading(path, sheetName);
	}
	
	/**
	 * Test method to validate login functionality with valid credentials.
	 * Uses test data provided by the "testdata1" data provider.
	 */
	
	@Test(dataProvider = "testdata1",groups = {"valid","run"},priority = 1)
	public void enterValidLogincredentials(String email,String pwd) {
		login.clickLoginicon();
		login.enterDetails(email,pwd);
		login.clickSubmit();
		assertEquals(email.contains(login.validateUser()),true);
		login.clickLogout();
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
	}
	
	/**
	 * Data provider method to provide test data for invalid login scenarios.
	 * Reads data from the "logininvalid.xlsx" Excel file.
	 *
	 * @return a 2D array of strings containing the test data
	 * @throws IOException if an error occurs while reading the Excel file
	 */
	
	@DataProvider(name = "testdata2")
	public String[][] getExcelDataInvalid() throws IOException
	{
		String path = System.getProperty("user.dir")+"\\Testdata\\logininvalid.xlsx";
		String sheetName = "Sheet1";
		return ExcelFileReading.excelFileReading(path, sheetName);
	}
	
	/**
	 * Test method to validate login with invalid credentials.
	 * Uses data provider "testdata2" to supply test data from "logininvalid.xlsx".
	 */
	
	@Test(dataProvider = "testdata2",groups = {"invalid"},priority = 2)
	public void enterInValidLogincredentials(String email,String password) {
		login.clickLoginicon();
		login.enterDetails(email, password);
		login.clickSubmit();
		assertEquals(true, login.validateLoginErrorMsg().isDisplayed());
		ReusableFunctions.takeScreenShot(System.getProperty("user.dir")+"/Screenshot/"+email+".jpg");
	}
	
	@AfterMethod(alwaysRun = true)
	public void captureScreenshotOfFail(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				Date d1 = new Date();
				FileUtils.copyFile(screenshot, new File("Screenshot/" + d1.getTime()+ "Maples"+"Loginfailure.jpg"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
}