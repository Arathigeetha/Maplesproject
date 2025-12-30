package com.maples.pom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.maples.base.ReusableFunctions;

//WishlistPom class for interacting with the wishlist page elements
public class WishlistPom {
	public WebDriver driver;
	public ReusableFunctions reusable;
	public WebDriverWait wait;

	// Constructor initializing WebDriver, ReusableFunctions, and WebDriverWait
	// objects
	public WishlistPom(WebDriver driver) {
		this.driver = driver;
		this.reusable = new ReusableFunctions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// WebElement declarations using @FindBy annotation
	@FindBy(xpath = "(//a[@class='wishlist-link'])[1]")
	WebElement wishlist_button;

	@FindBy(xpath = "(//div[@class='container'])[4]//header//h2")
	WebElement wishlist_heading;

	@FindBy(xpath = "(//td[@class='product-name'])[1]")
	WebElement first_item_name;

	@FindBy(xpath = "(//td[@class='product-name'])[2]")
	WebElement second_item_name;

	@FindBy(css = "[class='wishlist-title-container']")
	WebElement title;

	@FindBy(xpath = "//tr[@id='yith-wcwl-row-4867']/td/div/a")
	WebElement remove_first_item;

	@FindBy(css = "[id='yith-wcwl-row-4810']>td>div>a")
	WebElement remove_second_item;

	@FindBy(css = "[class='woocommerce-message']")
	WebElement product_removed_msg;

	@FindBy(css = "[class='entry-title']")
	WebElement move_to_title;

	@FindBy(xpath = "(//a[@class='wishlist-link'])[1]//span")
	WebElement wishlist_icon_count;

	@FindBy(xpath = "(//a[@class='wishlist-link'])[1]")
	WebElement wishlist_icon;

	@FindBy(css = "p[class='wishlist-empty']")
	WebElement wishlist_empty_msg;

	@FindBy(xpath = "//div[@class='yith-wcwl-add-button']/a")
	List<WebElement> pdts;

	@FindBy(css = "[class='wishlist-items-wrapper']>tr>td[class='product-name']>a")
	List<WebElement> wishlist_items_list;

	@FindBy(xpath = "(//div[@class='container'])[4]//header//h2")
	WebElement head_pdt_det;

	@FindBy(css = "[class='next']>a")
	WebElement next_button;

	@FindBy(xpath = "(//div[@class='yith-wcwl-add-button'])[1]//a//span")
	WebElement add_to_wishlist;

	@FindBy(linkText = "Browse wishlist")
	WebElement browse_wishlist;

	@FindBy(css = "th[class='product-name']>span")
	WebElement pdt_name_wishlist;

	// Click on Wishlist Button
	public void clickWishlistButton() {
		reusable.clickOnElement(wishlist_button);

	}

	// Validate first item in Wishlist
	public String validateFirstItem() {
		return first_item_name.getText();

	}

	// Scroll to Wishlist
	public void scrollToWishlist() {
		reusable.waitForElementToDisplay(title);
		reusable.scrollToElement(title);
	}

	// Validate second item in Wishlist
	public String validateSecondItem() {
		return second_item_name.getText();
	}

	// Remove first item from Wishlist
	public void removeFirstIteam() {
		reusable.clickOnElement(remove_first_item);
	}

	// Remove second item from Wishlist
	public void removeSecondIteam() {
		ReusableFunctions.delay(4000);
		reusable.clickOnElement(remove_second_item);
	}

	// Move to Wishlist Icon and return the count
	public String moveToWishlistIcon() {
		ReusableFunctions.clickJS(wishlist_icon);
		return wishlist_icon_count.getText();
	}

	// Take screenshot of empty Wishlist
	public void takeScreenshot() {
		ReusableFunctions
				.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Wishlist/" + "Emptywishlist.jpg");
	}

	// Add items to Wishlist
	public void addItemsToWishlist() {
		for (int i = 0; i <= 4; i += 2) {
			reusable.mouseHover(pdts.get(i));
			reusable.waitForElementToDisplay(pdts.get(i));
			reusable.clickOnElement(pdts.get(i));
			wait.until(ExpectedConditions.elementToBeClickable(pdts.get(i)));
			ReusableFunctions.delay(3000);
		}
	}

	// Validate Wishlist heading
	public String validateWishlist() {
		return wishlist_heading.getText();
	}

	// Select Wishlist item names and print them
	public void selectWishListItemnames() {
		reusable.scrollToElement(wishlist_heading);
		for (int i = 0; i < wishlist_items_list.size(); i++) {
			System.out.println(wishlist_items_list.get(i).getText());
		}
	}

	// Click on a Wishlist item
	public void clickElementOnWishlist() {
		reusable.waitForElementToDisplay(wishlist_items_list.get(0));
		reusable.mouseHover(wishlist_items_list.get(0));
		reusable.waitForElementToDisplay(wishlist_items_list.get(0));
		reusable.clickOnElement(wishlist_items_list.get(0));
		ReusableFunctions.clickJS(head_pdt_det);
	}

	// Click the next button until a new item is visible in the Wishlist
	public void clickNextUntilNewItemVisible() {
		while (true) {
			next_button.click();
			ReusableFunctions.clickJS(head_pdt_det);

			if (add_to_wishlist.isDisplayed()) {
				ReusableFunctions.clickJS(head_pdt_det);
				ReusableFunctions
						.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Wishlist/" + "NewItem.jpg");
				reusable.waitForElementToDisplay(add_to_wishlist);
				reusable.clickOnElement(add_to_wishlist);
				break;
			}
		}
	}

	// Click on the "Browse wishlist" link
	public void clickOnBrowseWishlist() {
		reusable.waitForElementToDisplay(browse_wishlist);
		reusable.clickOnElement(browse_wishlist);
	}

	// Take a screenshot of Wishlist items
	public void takeScreenshotWishListItems() {
		reusable.scrollToElement(pdt_name_wishlist);
		ReusableFunctions.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Wishlist/" + "listofitem.jpg");
	}

}