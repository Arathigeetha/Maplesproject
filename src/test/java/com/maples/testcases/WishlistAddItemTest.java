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
import org.testng.annotations.Test;

import com.maples.base.ReusableFunctions;
import com.maples.pom.CategoryPom;
import com.maples.pom.CheckOutPom;
import com.maples.pom.LoginPom;
import com.maples.pom.ProductPom;
import com.maples.pom.WishlistPom;


public class WishlistAddItemTest {
    public WebDriver driver;
    public ReusableFunctions rf;
    public LoginPom login;
    public WebDriverWait wait;
    public CategoryPom category;
    public ProductPom pdt;
    public WishlistPom wishlist;
    public CheckOutPom checkOut;
    
    // Method to open the browser and initialize necessary objects before the test class
    @BeforeClass
    public void openBrowser() {
        driver = ReusableFunctions.invokeBrowser();
        rf = new ReusableFunctions(driver);
        login = new LoginPom(driver);
        category = new CategoryPom(driver);
        pdt = new ProductPom(driver);
        wishlist = new WishlistPom(driver);
        checkOut = new CheckOutPom(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        rf.openWebsite("url");
    }

    // Test method for entering login credentials and verifying successful login
    @Test(priority = 1)
    public void enterLoginCredentials() {
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
        assertEquals(driver.getTitle(), "Buy Frozen Food Online: Order Heat & Eat Fresh Vegetarian, Chicken & Meat Products - Maples Food");
        login.clickLoginicon();
        login.enterDetails("mainproject264@gmail.com", "Fusion@2024");
        login.clickSubmit();
        assertEquals(login.validateUser().contains("mainproject264"), true);
    }
    
    // Test method for adding items to the wishlist and verifying the count
    @Test(priority = 2)
    public void addItemsToWishList() {
        category.moveToProduct();
        category.clickOnDiaryItem();
        assertEquals(category.validateTitleDiary().isDisplayed(), true);
        pdt.selectDiaryBrand();
        assertEquals(pdt.validateBrandName().contains("Epigamia"), true); 
        wishlist.addItemsToWishlist();
        assertEquals(category.moveToWishlistIcon(), "3"); 
    }   
    
    // Test method for testing various wishlist functionalities
    @Test(priority = 3)
    public void wishListTest() {
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/wishlist/");
        assertEquals(wishlist.validateWishlist(), "Wishlist");
        wishlist.selectWishListItemnames();
        wishlist.clickElementOnWishlist();
        wishlist.clickNextUntilNewItemVisible();
        wishlist.clickOnBrowseWishlist();
    }
    
    // Test method for browsing the wishlist and verifying the count
    @Test(priority = 4)
    public void browseWishlistTest() {
        assertEquals(wishlist.validateWishlist(), "Wishlist");
        wishlist.takeScreenshotWishListItems();
        category.moveToWishlistIcon();
        assertEquals(category.moveToWishlistIcon(), "4"); 
    }
    
    // Test method for adding items from wishlist to cart and verifying the count
    @Test(priority = 5)
    public void cartItemFromWishlist() {
        wishlist.clickElementOnWishlist();
        checkOut.addQuantityOfElement("3");
        checkOut.addToCartFromWishlist();
        assertEquals(checkOut.getCountOfCartItem(), "3");
        checkOut.clickOnViewCart();
        checkOut.clickCheckout();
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
