package com.maples.pom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.maples.base.ReusableFunctions;

//CartPom class for interacting with the cart page elements
public class CartPom {
	public WebDriver driver;
	public ReusableFunctions reusable;
	public WebDriverWait wait;

	// Constructor initializing WebDriver, ReusableFunctions, and WebDriverWait objects
	public CartPom(WebDriver driver) {
		this.driver = driver;
		this.reusable = new ReusableFunctions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	 /************WebElements declaration using @FindBy annotation************/
	@FindBy(xpath = "(//div[@class='cart-toggler'])[1]//a//span[@class='cart-icon']")
	WebElement cart_icon;

	@FindBy(css = "[class='entry-header']>h2")
	WebElement cart_name;

	@FindBy(xpath = "//td[@class='actions']//button")
	WebElement update_cart;

	@FindBy(css = "[class='woocommerce-info']")
	WebElement cart_item;

	@FindBy(css = "td[data-title='Product']")
	List<WebElement> count_cart_items;

	@FindBy(xpath = "(//td[@class='product-remove'])[2]//a")
	WebElement remove_button;

	@FindBy(css = "[class='quantity']>input")
	WebElement add_item;

	@FindBy(xpath = "//div[@class='woocommerce-message']")
	WebElement update_msg;

	@FindBy(css = "[class='woocommerce-message']")
	WebElement remove_msg;

	@FindBy(xpath = "(//span[@class='woocommerce-Price-amount amount'])[1]//bdi")
	WebElement price;

	@FindBy(css = "td[class='product-subtotal']>span>bdi")
	WebElement total;

	/********* Click on Cart Icon **********/
	public void clickCartIcon() {
		reusable.clickOnElement(cart_icon);
	}
	
	/********* Validate the title-cart **********/
	public String validateCart() {
		return cart_name.getText();
	}

	/********* Select items from cart **********/
	public void selectCartItems() {
		reusable.scrollToElement(cart_item);
		ReusableFunctions.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Cart/" + "Cart.jpg");
	}

	/********* Get items counts from cart **********/
	public int getCountOfCartItems() {
		return count_cart_items.size();
	}
	
	/********* remove items from cart **********/
	public void removeItem() {
		ReusableFunctions.delay(2000);
		reusable.clickOnElement(remove_button);
	}

	/********* Add items to cart **********/
	public void addItem(String number) {
		ReusableFunctions.delay(2000);
		reusable.setTextToInputField(add_item, number);
		
	}

	/********* Click on update button**********/
	public void clickUpdate() {
		reusable.clickOnElement(update_cart);
	}

	/********* Checking for Updation **********/
	public WebElement validateUpdateMsg() {
		ReusableFunctions.delay(2000);
		ReusableFunctions.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Cart/" + "ItemUpdated.jpg");
		return update_msg;
	}

	/********* Checking Remove Message is displayed**********/
	public WebElement validateRemoveMsg() {
		ReusableFunctions.delay(2000);
		reusable.mouseHover(remove_msg);
		ReusableFunctions.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Cart/" + "ItemRemoved.jpg");
		return remove_msg;
	}
	
	/********* Getting the price of item**********/
	public int getPriceOfItem() {
		return Integer.parseInt(price.getText().substring(1)) * 2;
	}

	/********* Getting Total price of items **********/
	public int getTotalPriceOfItem() {
		return Integer.parseInt(total.getText().substring(1));
	}

}
