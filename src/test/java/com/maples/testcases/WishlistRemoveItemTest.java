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
import com.maples.pom.WishlistPom;
@Listeners(com.maples.base.ExtentReportsListener.class)
public class WishlistRemoveItemTest {
	public WebDriver driver;
    public ReusableFunctions reusable;	
    public LoginPom log;
    public WishlistPom wish;
    public CategoryPom pom;
  private ExtentReportsListener extent;
  /**
   * Initializes the browser and necessary objects before executing the tests.
   * This method is included in the "run" group.
   */
    @BeforeClass(groups="run")
	 public void openBrowser()
	 {
		
		driver= ReusableFunctions.invokeBrowser();
		reusable = new ReusableFunctions(driver);
		log=new LoginPom(driver);
		wish=new WishlistPom(driver);
		pom=new CategoryPom(driver);
		
		
	 }
    /**
     * Method executed before each test method.
     * It opens the website using a reusable function, then asserts that the current URL matches the expected URL.
     */
    @BeforeMethod(alwaysRun=true)
	public void openWebsite()
	{
		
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
     * Test case for validating wishlists and removing items.
     * It clicks on the wishlist button, verifies wishlist existence, scrolls to wishlist items,
     * validates wishlist items against product page items, counts wishlist items,
     * removes items one by one and verifies the item count updates,
     * scrolls to wishlist again, takes a screenshot of the empty wishlist.
     */
    @Test(priority=2,groups="run")
    public void validateWishlistsAndRemoveItems()
    {
    	wish.clickWishlistButton();
    	assertEquals(wish.validateWishlist(),"Wishlist");
    	wish.scrollToWishlist();
    	assertEquals(true,wish.validateFirstItem().equals(pom.validateFirstItem()));
    	assertEquals(true,wish.validateSecondItem().equals(pom.validateSecondItem()));
    	assertEquals(pom.countWishlistItem(),2);
    	wish.removeFirstIteam();
        System.out.println(wish.moveToWishlistIcon());
        assertEquals(wish.moveToWishlistIcon(),"1");
        wish.removeSecondIteam();
        System.out.println(wish.moveToWishlistIcon());
        assertEquals(wish.moveToWishlistIcon(),"0");
        wish.scrollToWishlist();
        wish.takeScreenshot();
    }
    
    @AfterMethod(alwaysRun = true)
	public void captureScreenshotOfFail(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				Date d1 = new Date();
				FileUtils.copyFile(screenshot, new File("Screenshot/" + d1.getTime()+ "Maples"+"Wishlistfailure.jpg"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
}