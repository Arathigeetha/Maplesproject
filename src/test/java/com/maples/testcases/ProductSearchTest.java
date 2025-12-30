package com.maples.testcases;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.maples.base.ExtentReportsListener;
import com.maples.base.ReusableFunctions;
import com.maples.pom.AccountPom;
import com.maples.pom.LoginPom;
import com.maples.pom.ProductPom;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
@Listeners(com.maples.base.ExtentReportsListener.class)
public class ProductSearchTest {
	public WebDriver driver;
    public ReusableFunctions reusable;	
    public ProductPom pom;
    public LoginPom log;
    public AccountPom accnt;
    public WebDriverWait wait;
   private ExtentReportsListener extent;
   /**
    * Initializes the browser and necessary objects before executing the tests.
    * This method is included in groups "login" and "not".
    */
	@BeforeClass(groups={"login","not"})
	 public void openBrowser()
	 {
		
		
		driver= ReusableFunctions.invokeBrowser();
		reusable = new ReusableFunctions(driver);
		pom=new ProductPom(driver);
		log=new LoginPom(driver);
		accnt = new AccountPom(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	 }
	
	/**
     * Method executed before each test method.
     * It opens the website by fetching the URL from properties, then asserts that the current URL matches the expected URL.
     */
	@BeforeMethod(alwaysRun = true)
	public void openWebsite()
	{	
		ReusableFunctions.properties.get("url");
   	    reusable.openWebsite("url");
        assertEquals(driver.getCurrentUrl(),"https://maplesfood.com/");
	}
	
	/**
	 * Test case for searching products after logging in.
	 * It logs into the account, searches for a product, verifies search results,
	 * selects a brand, verifies the selected brand, performs another search,
	 * and verifies the absence of products for the second search item.
	 */
	@Test(groups= "login")
	public void searchProductByLogin()
	{
	
		log.clickLoginicon();
		log.enterDetails("fusionforce6@gmail.com", "Fusionforce@2024");
		log.clickSubmit();
		assertEquals(true, log.validateUser().equals("fusionforce6"));
	    pom.enterSearchbar("eggs");
	    pom.click();
	    assertEquals(pom.validateMessage().contains("Eggs"),true);
	    pom.chooseBrand();
	    assertTrue(pom.validateChoosedBrand().contains("Keggs"));
	    pom.moveToTop();
	    ReusableFunctions.delay(3000);
	    pom.enterSearchbar("chilly");
	    pom.click();
	    assertTrue(pom.validateSearchMessage().equals("No products were found matching your selection."));
	   
	}
	
	/**
	 * Test case for searching products without logging in.
	 * It searches for a product, verifies search results, takes a screenshot,
	 * selects brands, verifies the selected brand,
	 * performs additional actions like selecting another brand and moving to an element,
	 * and finally, verifies the URL.
	 */
		
	@Test(groups="not")
	public void searchProduct()
	{		
        pom.enterSearchbar("mutton");
        pom.click();
        assertEquals(pom.validateMessage().contains("Mutton"),true);
 		ReusableFunctions.takeScreenShot(System.getProperty("user.dir")+"/Screenshot/"+"/ProductSearchSort/"+".jpg");
 		pom.selectBrands();
 		assertTrue(pom.validateSelectedBrand().contains("CARNIVORE"));
        pom.selectFreshBrand();
        pom.moveToElement();
        assertEquals(driver.getCurrentUrl(),"https://maplesfood.com/?s=mutton&post_type=product&product-category=carnivore,fresh-pack");
   }
	
	@AfterMethod(alwaysRun = true)
	public void captureScreenshotOfFail(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				Date d1 = new Date();
				FileUtils.copyFile(screenshot, new File("Screenshot/" + d1.getTime()+ "Maples"+"Productfailure.jpg"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}
}