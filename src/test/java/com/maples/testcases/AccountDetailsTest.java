package com.maples.testcases;
import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.maples.base.ExtentReportsListener;
import com.maples.base.ReusableFunctions;
import com.maples.pom.AccountPom;
import com.maples.pom.LoginPom;
@Listeners(com.maples.base.ExtentReportsListener.class)
public class AccountDetailsTest {
	public WebDriver driver;
	public ReusableFunctions reusable;
	public AccountPom pom;
	public LoginPom log;
    private ExtentReportsListener extent;
    /**
     * Initializes the browser and necessary objects before executing the tests in the "run" group.
     */
	@BeforeClass(groups = "run")
	public void openBrowser() {
		
		driver = ReusableFunctions.invokeBrowser();
		reusable = new ReusableFunctions(driver);
		pom = new AccountPom(driver);
		log = new LoginPom(driver);
	}
	/**
	 * Test case for opening the website.
	 * It opens the specified URL using reusable function, then asserts that the current URL matches the expected URL.
	 */
	
	@Test(priority = 1,groups="run")
	public void openWebsite() {
		
		reusable.openWebsite("url");
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
	}
	/**
	 * Test case for logging into the account.
	 * It clicks on the login icon, enters the provided credentials, and submits.
	 * Finally, it asserts that the username displayed after login matches the expected username.
	 */
	
	@Test(priority = 2,groups="run")
	public void loginToAccount() {
		log.clickLoginicon();
		log.enterDetails("fusionforce6@gmail.com", "Fusionforce@2024");
		log.clickSubmit();
		assertEquals(true, log.validateUser().equals("fusionforce6"));
	}
	
	/**
	 * Test case for updating account details.
	 * It navigates to the account settings page, updates account information,
	 * verifies the URL of the account details page, updates account details, saves changes,
	 * and asserts that the success message matches the expected message.
	 */
	@Test(priority = 3,groups="run")
	public void updateAccountDetails() {
		
		
		pom.clickMyAccount();
		pom.clickAccountDetails();
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/my-account/edit-account/");
		pom.enterDetails("aisu","anilkumar");
		pom.enterPasswordDetails("Fusionforce@2024","Fusionforce@2024","Fusionforce@2024");
		pom.clickSaveChanges();
		assertEquals(true,pom.validateAccountMessage().equals("Account details changed successfully."));
		
	}
	
	/**
	 * Test case for adding a billing address.
	 * It navigates to the address settings page, adds a new address with provided details,
	 * saves the address, and asserts that the success message matches the expected message.
	 */
	
	@Test(priority=4,groups="run")
	public void addBillingAddress()
	{
		
		
		pom.clickAddresses();
		pom.enterAddress("porbandar", "bhuj","96436754");
    	pom.clickDownArrow();
		pom.selectState();
		pom.clickSaveAddress();
		assertEquals(true,pom.validateSaveAddressMessage().equals("Address changed successfully."));
	
	
	}
	
	/**
	 * Test case for adding a shipping address.
	 * It clicks on the add button to add a new shipping address with provided details,
	 * saves the address,
	 * asserts the visibility of a success message, logs out, and asserts the URL after logout.
	 */
	
	@Test(priority=5,groups="run")
	public void addShippingAddress()
	{
			
		pom.clickAddButton();
		pom.addShippingAddres("aisu","anilkumar","porbandar","bhuj");
		pom.clickDownArrow();
		pom.selectState();
		pom.clickSaveAddress();
		assertEquals(true,pom.validateMessage().isDisplayed());
		pom.moveToElement();
		log.clickLogout();
		assertEquals(driver.getCurrentUrl(),"https://maplesfood.com/");
	   
		
	}
	
	@AfterMethod(groups = "run")
	public void captureScreenshotOfFail(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				Date d1 = new Date();
				FileUtils.copyFile(screenshot, new File("Screenshot/" + d1.getTime()+ "Maples"+"Accountfailure.jpg"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
}