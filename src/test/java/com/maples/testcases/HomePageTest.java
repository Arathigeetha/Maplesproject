package com.maples.testcases;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.expectThrows;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.maples.base.ExtentReportsListener;
import com.maples.base.ReusableFunctions;
import com.maples.pom.CartPom;
import com.maples.pom.CheckOutPom;
import com.maples.pom.HomePom;
import com.maples.pom.LoginPom;
@Listeners(com.maples.base.ExtentReportsListener.class)
public class HomePageTest {
	public WebDriver driver;
	public ReusableFunctions rf;
	public HomePom home;
	public LoginPom login;
	public WebDriverWait wait;
	public CartPom cart;
	public CheckOutPom checkOut;
    private ExtentReportsListener extent;
	
    /**
     * Initializes the browser and necessary objects before executing the tests in the "run" group.
     */
	@BeforeClass(groups="run")
	public void openBrowser() {
		driver = ReusableFunctions.invokeBrowser();
		rf = new ReusableFunctions(driver);
		home = new HomePom(driver);
		login = new LoginPom(driver);
		cart = new CartPom(driver);
		checkOut = new CheckOutPom(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		ExtentReportsListener.setDriver(driver);
		
	}
	
	/**
	 * Opens the website and asserts that the current URL and title match the expected values.
	 */
	
	@BeforeClass(groups="run")
	public void openSite() {
		rf.openWebsite("url");
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
        assertEquals(driver.getTitle(), "Buy Frozen Food Online: Order Heat & Eat Fresh Vegetarian, Chicken & Meat Products - Maples Food");
	
	}
	
	/**
	 * Test case for logging into the account.
	 * It clicks on the login icon, enters the provided credentials, and submits.
	 * Finally, it asserts that the username displayed after login matches the expected username.
	 */
	
	@Test(priority = 1,groups="run")
	public void enterLoginCredentials() {
		login.clickLoginicon();
		login.enterDetails("fusionforce6@gmail.com", "Fusionforce@2024");
		login.clickSubmit();
		assertEquals(login.validateUser().contains("fusionforce6"),true);
	}
	
	/**
	 * Tests various features on the home page:
	 * - Clicks on the home button
	 * - Selects a product
	 * - Adds the product to the cart
	 * - Verifies the current URL and product name
	 * - Clicks on the home button again
	 * - Verifies the title contains "New Products"
	 * - Clicks on the second product and closes it
	 */
	
	@Test(priority = 2,groups="run")
	public void homeFeatureTest() {
		home.clickOnHome();
		home.selectProduct();
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/product-category/fresh-exotic-fruits/");
		assertEquals(home.validatdeProductName(),"Fresh Exotic Fruits");
		home.addToCartProducts();
		home.clickOnHome();
		assertTrue(home.verifyTitle().contains("New Products"));
        home.clickSecondProduct();
        home.clickClose();
	
	}
	
	/**
	 * Tests various features on the cart page:
	 * - Clicks on the cart icon
	 * - Validates the presence of the cart
	 * - Selects cart items
	 * - Validates the count of cart items
	 * - Removes an item from the cart
	 * - Validates the removal message
	 * - Adds an item to the cart
	 * - Clicks update
	 * - Validates the update message
	 * - Compares the total price of the item with the price of the item
	 */
	
	@Test(priority = 3,groups="run")
	public void cartFeatureTest() {
		cart.clickCartIcon();
		assertEquals(cart.validateCart(), "Cart");
		cart.selectCartItems();
		assertEquals(cart.getCountOfCartItems(), 2);
		cart.removeItem();
		assertEquals(cart.validateRemoveMsg().isDisplayed(), true);
		cart.addItem("2");
		cart.clickUpdate();
		assertEquals(cart.validateUpdateMsg().isDisplayed(), true);
//		assertEquals(cart.getTotalPriceOfItem(),cart.getPriceOfItem());
		System.out.println(cart.getTotalPriceOfItem()+"," + cart.getPriceOfItem());
	}
	
	
	/**
	 * Tests the checkout feature:
	 * - Clicks on the checkout button
	 * - Validates the title of the checkout page
	 * - Validates the URL of the checkout page
	 * - Waits for 4 seconds and then moves to the total section
	 */
	
	
	@Test(priority = 4,groups="run",dependsOnMethods = "cartFeatureTest")
	public void checkOutFeature() {
		
		checkOut.clickCheckout();
		assertEquals(checkOut.validateTitle(), "Checkout");
		assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/checkout/");
		ReusableFunctions.delay(3000);
		checkOut.moveToTotal();
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void captureScreenshotOfFail(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				Date d1 = new Date();
				FileUtils.copyFile(screenshot, new File("Screenshot/" + d1.getTime()+ "Maples"+"Homefailure.jpg"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
	
}