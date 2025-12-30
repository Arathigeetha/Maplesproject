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

public class CategoryPom {
    public WebDriver driver;
    public ReusableFunctions reusable;
    public WebDriverWait wait;

    // Constructor initializing WebDriver, ReusableFunctions, and WebDriverWait objects
    public CategoryPom(WebDriver driver) {
        this.driver = driver;
        this.reusable = new ReusableFunctions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // WebElements declaration using @FindBy annotation
    @FindBy(xpath = "(//span[@class='link_content'])[3]")
    WebElement product;

    @FindBy(linkText = "Bakery")
    WebElement bakery_click;

    @FindBy(linkText = "Dairy Products")
    WebElement diary_pdt;

    @FindBy(css = "[class='entry-header shop-title']")
    WebElement red_velvet_cake_title;

    @FindBy(css = "[class='woocommerce-result-count']")
    WebElement first_pdt;

    @FindBy(xpath = "(//li[@class='add-to-wishlist'])[1]")
    WebElement wishlist;

    @FindBy(xpath = "(//div[@class='yith-wcwl-add-button']/a)[1]")
    WebElement wishlist_icon;

    @FindBy(xpath = "(//li[@class='add-to-wishlist'])[3]")
    WebElement second_item;

    @FindBy(xpath = "(//div[@class='yith-wcwl-add-button'])[1]/a")
    WebElement second_wishlist;

    @FindBy(xpath = "//td[@class='product-name']")
    List<WebElement> wishlist_item_count;

    @FindBy(xpath = "(//a[@class='wishlist-link'])[1]")
    WebElement wishlist_button;

    @FindBy(xpath = "(//a[@class='wishlist-link'])[1]//span")
    WebElement Wishlist_icon_count;

    @FindBy(css = "[class='wishlist-title-container']")
    WebElement title;

    @FindBy(css = "[class='entry-header shop-title']>h1")
    WebElement diary_title;

    @FindBy(xpath = "(//td[@class='product-name'])[1]")
    WebElement first_item_name;

    @FindBy(xpath = "(//td[@class='product-name'])[2]")
    WebElement second_item_name;

    // Method to move to the Product category
    public void moveToProduct() {
        reusable.mouseHover(product);
    }

    // Method to move to the Bakery category
    public void moveToBakery() {
        ReusableFunctions.delay(3000);
        reusable.clickOnElement(bakery_click);
    }

    // Method to validate search results
    public String validateSearchResults() {
        return red_velvet_cake_title.getText();
    }

    // Method to move to the first product
    public void moveToFirstProduct() {
        reusable.scrollToElement(first_pdt);
        ReusableFunctions.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/" + "/CategoryRedVelvet/" + ".jpg");
    }

    // Method to move to the Wishlist
    public void moveToWishlist() {
        ReusableFunctions.delay(3000);
        reusable.mouseHover(wishlist_icon);
        reusable.clickOnElement(wishlist_icon);
    }

    // Method to move to the second item and add it to the Wishlist
    public void moveToSecondItem() {
        ReusableFunctions.delay(4000);
        reusable.mouseHover(second_item);
        reusable.clickOnElement(second_wishlist);
        ReusableFunctions.delay(4000);
        reusable.clickOnElement(wishlist_button);
        reusable.scrollToElement(title);
        ReusableFunctions.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/" + "/Wishlistitems/" + ".jpg");
    }

    // Method to count Wishlist items
    public int countWishlistItem() {
        return wishlist_item_count.size();
    }

    // Method to click on the Dairy item
    public void clickOnDiaryItem() {
        reusable.waitForElementToDisplay(diary_pdt);
        reusable.mouseHover(diary_pdt);
        reusable.clickOnElement(diary_pdt);
    }

    // Method to validate the title of the Dairy page
    public WebElement validateTitleDiary() {
        return diary_title;
    }

    // Method to validate the name of the second item
    public String validateSecondItem() {
        return second_item_name.getText();
    }

    // Method to validate the name of the first item
    public String validateFirstItem() {
        return first_item_name.getText();
    }

    // Method to move to the Wishlist icon and return the Wishlist icon count
    public String moveToWishlistIcon() {
        ReusableFunctions.clickJS(wishlist_button);
        return Wishlist_icon_count.getText();
    }
}
