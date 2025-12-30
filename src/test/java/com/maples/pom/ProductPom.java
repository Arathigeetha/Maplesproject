package com.maples.pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.maples.base.ReusableFunctions;

public class ProductPom {
    public WebDriver driver;
    public ReusableFunctions reusable;
    public WebDriverWait wait;
    
    // Constructor initializing WebDriver, ReusableFunctions, and WebDriverWait objects
    public ProductPom(WebDriver driver) {
        this.driver = driver;
        this.reusable = new ReusableFunctions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    // WebElements declaration using @FindBy annotation
    @FindBy(css = "[class='ws']")
    WebElement searchbar;
    
    @FindBy(xpath = "//button[@class='button-search searchsubmit productsearchsubmit']")
    WebElement entersearch;
    
    @FindBy(css = "[class='entry-header shop-title']")
    WebElement msg;
    
    @FindBy(xpath = "(//div[@class='wcpf-input-container'])[1]")
    WebElement carnivore;
    
    @FindBy(xpath = "(//div[@class='product-name'])[1]")
    WebElement validateBrandname;
    
    @FindBy(xpath = "//div[@class='list-col8']")
    WebElement movetoelement;
    
    @FindBy(xpath = "(//div[@class='wcpf-input-container'])[2]")
    WebElement fresh;
    
    @FindBy(xpath = "(//div[@class='wcpf-input-container'])[3]")
    WebElement epigamia;
    
    
    @FindBy(xpath = "(//div[@class='product-name'])[1]//a")
    WebElement brandName;
    
    @FindBy(xpath = "(//div[@class='wcpf-input-container'])[1]")
    WebElement eggbrand;
    
    @FindBy(xpath = "(//div[@class='product-name'])[7]")
    WebElement verifytext;
    
    @FindBy(xpath = "(//li[@class='cat-item cat-item-283'])[2]")
    WebElement move;
    
    @FindBy(xpath = "//div//p[@class='woocommerce-info']")
    WebElement message;
    
    @FindBy(xpath = "(//span[@class='cart-icon'])[2]")
    WebElement symbol;
    
    // Enter search keyword in the search bar
    public void enterSearchbar(String data) {
        reusable.setTextToInputField(searchbar, data);
    }
    
    // Click on the search button
    public void click() {
        reusable.clickOnElement(entersearch);
    }
    
    // Validate the search message
    public String validateMessage() {
        return msg.getText();
    }
    
    // Select brand "Carnivore"
    public void selectBrands() {
        reusable.clickOnElement(carnivore);
    }
    
    // Select diary brand "Epigamia"
    public void selectDiaryBrand() {
        reusable.waitForElementToDisplay(epigamia);
        reusable.mouseHover(epigamia);
        reusable.clickOnElement(epigamia);
    }
    
    // Validate the selected brand name
    public String validateSelectedBrand() {
        return validateBrandname.getText();
    }
    
    // Move to the element
    public void moveToElement() {
        reusable.waitForElementToDisplay(movetoelement);
        reusable.mouseHover(movetoelement);
    }
    
    // Select brand "Fresh"
    public void selectFreshBrand() {
        ReusableFunctions.delay(3000);
        reusable.clickOnElement(fresh);
    }
    
    
    // Validate the brand name
    public String validateBrandName() {
        ReusableFunctions.delay(3000);
        reusable.mouseHover(brandName);
        return brandName.getText();
    }
    
    // Choose brand
    public void chooseBrand() {
        reusable.clickOnElement(eggbrand);
    }
    
    // Validate the chosen brand
    public String validateChoosedBrand() {
        return verifytext.getText();
    }
    
    // Move to the top
    public void moveToTop() {
        reusable.mouseHover(move);
    }
    
    // Validate the search message
    public String validateSearchMessage() {
        return message.getText();
    }
    
    // Move to symbol
    public void moveToSymbol() {
        reusable.waitForElementToDisplay(symbol);
        reusable.mouseHover(symbol);
    }
}
