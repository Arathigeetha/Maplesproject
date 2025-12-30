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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.maples.base.ExtentReportsListener;
import com.maples.base.ReusableFunctions;
import com.maples.pom.CategoryPom;
import com.maples.pom.LoginPom;
import com.maples.pom.ProductPom;
import com.maples.pom.WishlistPom;
@Listeners(com.maples.base.ExtentReportsListener.class)
public class CategoryTest {
	public WebDriver driver;
    public ReusableFunctions reusable;	
    public LoginPom log;
    public CategoryPom pom;
    public ProductPom pro;
    public WishlistPom wish;
    private ExtentReportsListener extent;
    /**
     * Initializes the browser and necessary objects before executing the tests in the "run" group.
     */
    @BeforeClass(groups="run")
	 public void openBrowser()
	 {	
		driver= ReusableFunctions.invokeBrowser();
		reusable = new ReusableFunctions(driver);
		log=new LoginPom(driver);
		pom = new CategoryPom(driver);
		pro=new ProductPom(driver);
		wish=new WishlistPom(driver);		
	 }
    /**
     * Method executed before each test method.
     * It opens the website by fetching the URL from properties, then asserts that the current URL matches the expected URL.
     */
    @BeforeMethod(alwaysRun=true)
	public void openWebsite()
	{
		
		ReusableFunctions.properties.get("url");
   	    reusable.openWebsite("url");
        assertEquals(driver.getCurrentUrl(),"https://maplesfood.com/");
	}
    /**
	 * Test case for logging into the account.
	 * It clicks on the login icon, enters the provided credentials, and submits.
	 * Finally, it asserts that the username displayed after login matches the expected username.
	 */
    @Test(priority=1,groups="run")
    public void loginToAccount()
    {
    	
    	
    	log.clickLoginicon();
    	log.enterDetails("fusionforce6@gmail.com","Fusionforce@2024");
    	log.clickSubmit();
    	assertEquals(true,log.validateUser().contains("fusionforce6"));
    }
    /**
     * Test case for category-related functionalities.
     * It navigates to product categories, performs a search for a specific product, verifies the search results,
     * interacts with wishlist items, asserts item counts, and validates items in the wishlist.
     * Finally, it logs out of the account.
     */
    @Test(priority=2,groups="run")
    public void categoryTest()
    {
    	
    	pom.moveToProduct();
    	pom.moveToBakery();
    	assertEquals(driver.getCurrentUrl(),"https://maplesfood.com/product-category/bakery/");
    	pro.enterSearchbar("red velvet cake");
        pro.click();
        System.out.println(pom.validateSearchResults());
        assertEquals(true,pom.validateSearchResults().contains("Red Velvet Cake"));
    	pom.moveToFirstProduct();
    	pom.moveToWishlist();
	    pom.moveToSecondItem();
	    assertEquals(pom.countWishlistItem(),2);
	    assertEquals(true,pom.validateFirstItem().equals("Tbd Red Velvet Cup Cake 150gm"));
	    assertEquals(true,pom.validateSecondItem().equals("Tbd Red Velvet Cake 150gm"));
    	log.clickLogout();
    	
    }
    
    @AfterMethod(alwaysRun = true)
	public void captureScreenshotOfFail(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				Date d1 = new Date();
				FileUtils.copyFile(screenshot, new File("Screenshot/" + d1.getTime()+ "Maples"+"failure.jpg"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
}
