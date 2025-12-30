package com.maples.stepdefinitions;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.maples.pom.CategoryPom;
import com.maples.pom.CheckOutPom;
import com.maples.pom.LoginPom;
import com.maples.pom.ProductPom;
import com.maples.pom.WishlistPom;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WishlistTest {
    public WebDriver driver = Hooks.driver;
    public LoginPom login;
    public WebDriverWait wait;
    public CategoryPom category;
    public ProductPom pdt;
    public WishlistPom wishlist;
    public CheckOutPom checkOut;
    
    // Constructor initializing all necessary page objects and WebDriverWait
    public WishlistTest() {
        login = new LoginPom(driver);
        category = new CategoryPom(driver);
        pdt = new ProductPom(driver);
        wishlist = new WishlistPom(driver);
        checkOut = new CheckOutPom(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    // Step definition for verifying user is on Maples Food website
    @Given("User is on Maples Food website")
    public void user_is_on_maples_food_website() {
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
        assertEquals(driver.getTitle(), "Buy Frozen Food Online: Order Heat & Eat Fresh Vegetarian, Chicken & Meat Products - Maples Food");
    }

    // Step definition for logging in with valid credentials
    @When("User logs in with valid credentials email as {string} and password as {string}")
    public void user_logs_in_with_valid_credentials_email_as_and_password_as(String string, String string2) {
        login.clickLoginicon();
        login.enterDetails("mainproject264@gmail.com", "Fusion@2024");
        login.clickSubmit();
    }

    // Step definition for verifying successful login
    @Then("User should be successfully logged in")
    public void user_should_be_successfully_logged_in() {
        assertEquals(login.validateUser().contains("mainproject264"), true);
    }
    
    // Step definition for selecting a category from products
    @Then("User select a category from products")
    public void user_select_a_category_from_products() {
        category.moveToProduct();
        category.clickOnDiaryItem();
        assertEquals(category.validateTitleDiary().isDisplayed(), true);
    }

    // Step definition for selecting a product brand
    @Then("User select a product brand")
    public void user_select_a_product_brand() {
        pdt.selectDiaryBrand();
        assertEquals(pdt.validateBrandName().contains("Epigamia"), true); 
    }

    // Step definition for adding items to the wishlist
    @Then("User adds items to the wishlist")
    public void user_adds_items_to_the_wishlist() {
        wishlist.addItemsToWishlist(); 
    }
    
    // Step definition for checking the wishlist count
    @Then("User should check the wishlist count {string}")
    public void user_should_check_the_wishlist_count(String string) {
        assertEquals(wishlist.moveToWishlistIcon(), string);
    }

    // Step definition for navigating to the wishlist
    @When("User navigates to the wishlist")
    public void user_navigates_to_the_wishlist() {
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/wishlist/");
    }

    // Step definition for verifying the wishlist page
    @Then("User should see the wishlist page")
    public void user_should_see_the_wishlist_page() {
        assertEquals(wishlist.validateWishlist(), "Wishlist");
    }

    // Step definition for selecting items' names from the wishlist
    @When("User selects items name from the wishlist")
    public void user_selects_items_name_from_the_wishlist() {
        wishlist.selectWishListItemnames();
    }
    
    // Step definition for selecting the wishlist item
    @When("User selects the wishlist item")
    public void user_selects_the_wishlist_item() {
        wishlist.clickElementOnWishlist();
    }

    // Step definition for clicking on the next button until a new item is visible
    @When("User clicks on the next button until a new item is visible")
    public void user_clicks_on_the_next_button_until_a_new_item_is_visible() {
        wishlist.clickNextUntilNewItemVisible();
    }

    // Step definition for clicking on the browse wishlist button
    @When("User clicks on browse wishlist button")
    public void user_clicks_on_browse_wishlist_button() {
        wishlist.clickOnBrowseWishlist();
        assertEquals(wishlist.validateWishlist(), "Wishlist");
    }
    
    // Step definition for taking a screenshot of wishlist items
    @Then("User should take screenshot of wishlist items")
    public void user_should_take_screenshot_of_wishlist_items() {
        wishlist.takeScreenshotWishListItems();
        assertEquals(category.moveToWishlistIcon(), "4"); 
    }
}
