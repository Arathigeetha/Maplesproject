package com.maples.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.maples.base.ReusableFunctions;

public class AccountPom {
	public WebDriver driver;
	public ReusableFunctions rf;

	// Constructor initializing WebDriver and ReusableFunctions objects
	public AccountPom(WebDriver driver) {
		this.driver = driver;
		this.rf = new ReusableFunctions(driver);
		PageFactory.initElements(driver, this);
	}

	// WebElements declaration using @FindBy annotation
	@FindBy(xpath = "(//a)[98]")
	WebElement my_account;
	@FindBy(linkText = "Account details")
	WebElement account_details;
	@FindBy(css = "[class='password-input']>[id='password_current']")
	WebElement current_password;
	@FindBy(xpath = "//div[@class='woocommerce-MyAccount-content']//input[@id='account_first_name']")
	WebElement first_name;
	@FindBy(css = "[class='password-input']>[id='password_1']")
	WebElement new_password;
	@FindBy(xpath = "//div[@class='woocommerce-MyAccount-content']//input[@id='account_last_name']")
	WebElement lname;
	@FindBy(css = "[class='password-input']>[id='password_2']")
	WebElement confirm_password;
	@FindBy(xpath = "//div[@class='woocommerce-MyAccount-content']/p/strong")
	WebElement validate_username;
	@FindBy(css = "[class='woocommerce-Button button']")
	WebElement submit_button;

	@FindBy(css = "[class='woocommerce-message']")
	WebElement account_created;

	@FindBy(linkText = "Addresses")
	WebElement addresses;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']//input[@name='billing_address_1']")
	WebElement street_name;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']/input[@id='billing_city']")
	WebElement city;

	@FindBy(xpath = "//div[@class='u-column1 col-1 woocommerce-Address']//a[1]")
	WebElement edit;

	@FindBy(xpath = "//span[@class='select2-selection__rendered']")
	WebElement down_arrow;

	@FindBy(xpath = "//span[@class='select2-results']")
	WebElement state;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']/input[@id='billing_postcode']")
	WebElement pin;

	@FindBy(css = "[class='woocommerce-input-wrapper']>[id='billing_phone']")
	WebElement phone_number;

	@FindBy(css = "[name='save_address']")
	WebElement save_addres;

	@FindBy(xpath = "//div[@class='woocommerce-message']")
	WebElement address_changed;

	@FindBy(xpath = "//div[@class='u-column2 col-2 woocommerce-Address']//a[1]")
	WebElement add;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']//input[@id='shipping_first_name']")
	WebElement user_first_name;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']//input[@id='shipping_last_name']")
	WebElement user_last_name;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']//input[@name='shipping_address_1']")
	WebElement street;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']/input[@id='shipping_city']")
	WebElement city_name;

	@FindBy(xpath = "//span[@class='woocommerce-input-wrapper']/input[@id='shipping_postcode']")
	WebElement pincode;

	@FindBy(css = "[class='u-column1 col-1 woocommerce-Address']>header>a")
	WebElement move_to_edit;

	// Click on "My Account" link
	public void clickMyAccount() {
		rf.clickOnElement(my_account);
	}

	// Click on "Account details" link
	public void clickAccountDetails() {
		rf.clickOnElement(account_details);
	}

	// Enter details in the account details section
	public void enterDetails(String name, String lastname) {
		rf.setTextToInputField(first_name, name);
		rf.setTextToInputField(lname, lastname);
	}

	// Enter password details
	public void enterPasswordDetails(String curntpassword, String nepassword, String confmpassword) {
		rf.setTextToInputField(current_password, curntpassword);
		rf.setTextToInputField(new_password, nepassword);
		rf.setTextToInputField(confirm_password, confmpassword);
	}

	// Validate the username message
	public String validateUsername() {
		return validateMessage().getText();
	}

	// Click on "Save Changes" button
	public void clickSaveChanges() {
		rf.clickOnElement(submit_button);
	}

	// Validate the account message
	public String validateAccountMessage() {
		return account_created.getText();
	}

	// Click on "Addresses" link
	public void clickAddresses() {
		rf.clickOnElement(addresses);
		rf.clickOnElement(edit);
	}

	// Enter address details
	public void enterAddress(String sname, String cname, String pnumber) {
		rf.setTextToInputField(street_name, sname);
		rf.setTextToInputField(city, cname);
		rf.setTextToInputField(phone_number, pnumber);
	}

	// Click on the down arrow
	public void clickDownArrow() {
		rf.clickOnElement(down_arrow);
	}

	// Select state
	public void selectState() {
		rf.clickOnElement(state);
	}

	// Click on "Save Address" button
	public void clickSaveAddress() {
		rf.clickOnElement(save_addres);
	}

	// Validate the save address message
	public String validateSaveAddressMessage() {
		return address_changed.getText();
	}

	// Click on "Add" button
	public void clickAddButton() {
		rf.clickOnElement(add);
	}

	// Add shipping address
	public void addShippingAddres(String name, String lname, String streetname, String city) {
		rf.setTextToInputField(user_first_name, name);
		rf.setTextToInputField(user_last_name, lname);
		rf.setTextToInputField(street, streetname);
		rf.setTextToInputField(city_name, city);
	}

	// Validate the message
	public WebElement validateMessage() {
		return address_changed;
	}
	
	public void moveToElement() {
		rf.scrollToElement(address_changed);
	}


}
