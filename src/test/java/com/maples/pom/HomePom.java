package com.maples.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.maples.base.ReusableFunctions;

//HomePom class for interacting with the home page elements
public class HomePom {
	public WebDriver driver;
	public ReusableFunctions reusable;
	public WebDriverWait wait;

	// Constructor initializing WebDriver, ReusableFunctions, and WebDriverWait objects
	public HomePom(WebDriver driver) {
		this.driver = driver;
		this.reusable = new ReusableFunctions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	// WebElement declarations using @FindBy annotation
	@FindBy(xpath = "(//span[@class='link_text'])[1]")
	WebElement home;

	@FindBy(xpath = "(//div[@class='procat-box gray-bg'])[2]//h3")
	WebElement pdt1;

	@FindBy(css = "[class='entry-title']")
	WebElement pdt_title;

	@FindBy(xpath = "(//li[@class='add-to-cart'])[1]")
	WebElement data;

	@FindBy(css = "[class='product-info']>h4")
	WebElement data_name;

	@FindBy(xpath = "//div[@class='close']")
	WebElement close;

	@FindBy(xpath = "(//div[@class='heading-title style1 '])[1]//h3")
	WebElement title;

	@FindBy(xpath = "(//li[@class='add-to-cart']/p//a)[3]")
	WebElement second_item;

	@FindBy(css = "[class='product-info']>h4")
	WebElement second_itemName;

	@FindBy(css = "[class='close']>i")
	WebElement close2;

	// Click on Home
	public void clickOnHome() {
		reusable.clickOnElement(home);
	}

	// Select Product and click on the pdt
	public void selectProduct() {
		reusable.clickOnElement(pdt1);
	}

	// validate product name
	public String validatdeProductName() {
		return pdt_title.getText();
	}

	// add product to cart
	public void addToCartProducts() {

		reusable.mouseHover(data);
		reusable.clickOnElement(data);
		reusable.waitForElementToDisplay(close);
		wait.until(ExpectedConditions.elementToBeClickable(close));
		reusable.mouseHover(close);
		ReusableFunctions
				.takeScreenShot(System.getProperty("user.dir") + "/Screenshot/Home/" + data_name.getText() + ".jpg");
		reusable.clickOnElement(close);

	}

	// verify the title
	public String verifyTitle() {
		reusable.mouseHover(title);
		return title.getText();
	}

	//Click on second product
	public void clickSecondProduct() {
		reusable.mouseHover(second_item);
		reusable.clickOnElement(second_item);
	}
	
    //Click on close button
	public void clickClose() {
		reusable.waitForElementToDisplay(close2);
		wait.until(ExpectedConditions.elementToBeClickable(close2));
		reusable.mouseHover(close2);
		ReusableFunctions.takeScreenShot(
				System.getProperty("user.dir") + "/Screenshot/Home/" + second_itemName.getText() + ".jpg");
		reusable.clickOnElement(close2);
	}

}
