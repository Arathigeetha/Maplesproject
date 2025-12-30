package com.maples.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.maples.base.ReusableFunctions;

public class CheckOutPom {
    public WebDriver driver;
    public ReusableFunctions reusable;
    public WebDriverWait wait;

    // Constructor initializing WebDriver, ReusableFunctions, and WebDriverWait objects
    public CheckOutPom(WebDriver driver) {
        this.driver = driver;
        this.reusable = new ReusableFunctions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // WebElement declaration using @FindBy annotation
    @FindBy(xpath = "//div[@class='wc-proceed-to-checkout']//a")
    WebElement check_out;

    @FindBy(css="[class='entry-header']>h2")
    WebElement title;

    @FindBy(xpath = "//div[@class='quantity']//input")
    WebElement item_quantity;

    @FindBy(css = "[class='single_add_to_cart_button button alt']")
    WebElement wishlist_add_to_cart;

    @FindBy(xpath = "(//div[@class='cart-toggler']/a/span)[1]//span")
    WebElement count_cart_item;

    @FindBy(xpath = "(//p[@class='woocommerce-mini-cart__buttons buttons']//a)[1]")
    WebElement view_cart;

    @FindBy(xpath = "(//span[@class='woocommerce-Price-amount amount'])[1]//bdi")
    WebElement price;
    
    @FindBy(css="[id='order_review_heading']")
	WebElement move_to_place_order;

    // Method to add item to cart from wishlist
    public void addToCartFromWishlist() {
        reusable.clickOnElement(wishlist_add_to_cart);
    }

    // Method to validate the title
    public String validateTitle() {
        return title.getText();
    }

    // Method to add quantity of element
    public void addQuantityOfElement(String qty) {
        reusable.setTextToInputField(item_quantity, qty);
    }

    // Method to get count of cart item
    public String getCountOfCartItem() {
        reusable.scrollToElement(count_cart_item);
        reusable.mouseHover(count_cart_item);
        return count_cart_item.getText();
    }

    // Method to click on view cart
    public void clickOnViewCart() {
        reusable.waitForElementToDisplay(view_cart);
        reusable.clickOnElement(view_cart);
    }

    // Method to click on checkout
    public void clickCheckout() {
    	ReusableFunctions.delay(3000);
        reusable.mouseHover(check_out);
        reusable.waitForElementToDisplay(check_out);
        reusable.clickOnElement(check_out);
    }
    
    //Method to move your order
    public void moveToTotal()
	{
		reusable.scrollToElement(move_to_place_order);
	}
}
