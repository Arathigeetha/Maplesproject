package com.maples.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPom {
    public WebDriver driver;
    
    // Constructor initializing WebDriver and PageFactory
    public SignUpPom(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // WebElements declaration using @FindBy annotation
    @FindBy(xpath = "//div[@class='login-logout-links']//a[2]")
    WebElement sign_up;
    
    @FindBy(xpath = "//div[@class='u-column2 col-2']//p[@class='woocommerce-form-row woocommerce-form-row--wide form-row form-row-wide']//input")
    WebElement mail_id;
    
    @FindBy(css = "[class='woocommerce-form-row form-row']>button")
    WebElement register;
    
    @FindBy(xpath = "//div[@class='woocommerce-MyAccount-content']//p//strong")
    WebElement usname;
    
    @FindBy(xpath = "//div[@class='woocommerce-notices-wrapper']/ul/li/strong")
    WebElement err_msg;
    
    // Click on the Sign Up link
    public void clickSignUp() {
        sign_up.click();
    }
    
    // Enter email address
    public void enterEmail(String email) {
        mail_id.sendKeys(email);
    }
    
    // Click the Register button
    public void clickRegister() {
        register.click();
    }
    
    // Validate username
    public WebElement validateUserName() {
        return usname;
    }
    
    // Validate error message
    public String validateErrorMessage() {
        return err_msg.getText();
    }
}
