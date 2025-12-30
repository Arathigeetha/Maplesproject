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

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckoutTest {
    public WebDriver driver = Hooks.driver;
    public LoginPom login;
    public WebDriverWait wait;
    public CategoryPom category;
    public ProductPom pdt;
    public WishlistPom wishlist;
    public CheckOutPom checkOut;
    
    // Constructor initializing all necessary Page Object classes
    public CheckoutTest() {
        login = new LoginPom(driver);
        category = new CategoryPom(driver);
        pdt = new ProductPom(driver);
        wishlist = new WishlistPom(driver);
        checkOut = new CheckOutPom(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Step definition for adding quantity to the cart
    @When("User adds quantity of {string} to the cart")
    public void user_adds_quantity_of_to_the_cart(String string) {
        checkOut.addQuantityOfElement("3");
    }

    // Step definition for adding items to the cart from wishlist
    @When("User adds items to the cart from the wishlist")
    public void user_adds_items_to_the_cart_from_the_wishlist() {
        checkOut.addToCartFromWishlist();   
    }

    // Step definition for verifying the count of items in the cart
    @Then("User should see {string} items in the cart")
    public void user_should_see_items_in_the_cart(String string) {
        assertEquals(checkOut.getCountOfCartItem(), string); 
    }

    // Step definition for clicking on the view cart button
    @When("User clicks on view cart button")
    public void user_clicks_on_view_cart_button() {
        checkOut.clickOnViewCart();
    }

    // Step definition for verifying redirection to the cart page
    @Then("User should be directed to the cart page")
    public void user_should_be_directed_to_the_cart_page() {
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/cart/");
    }
    
    // Step definition for proceeding to checkout
    @Then("User proceeds to checkout")
    public void user_proceeds_to_checkout() {
        checkOut.clickCheckout();
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/checkout/");
    }
}
