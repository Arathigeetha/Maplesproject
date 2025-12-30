package com.maples.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.maples.base.ReusableFunctions;

public class LoginPom {
    public WebDriver driver;
    public ReusableFunctions reusable;

    // Constructor initializing WebDriver and ReusableFunctions objects
    public LoginPom(WebDriver driver) {
        this.driver = driver;
        this.reusable = new ReusableFunctions(driver);
        PageFactory.initElements(driver, this);
    }

    // WebElement declaration using @FindBy annotation
    @FindBy(xpath = "//div[@class='login-logout-links']//a[1]")
    WebElement loginIcon;

    @FindBy(id="username")
    WebElement uname;

    @FindBy(id="password")
    WebElement upassword;

    @FindBy(css="[class='woocommerce-button button woocommerce-form-login__submit']")
    WebElement submit;

    @FindBy(xpath = "//div[@class='login-logout-links']//a[2]")
    WebElement logout;

    @FindBy(linkText = "Logout")
    WebElement my_acct_logout;

    @FindBy(xpath="//div[@class='woocommerce-MyAccount-content']/p/strong")
    WebElement msg;

    @FindBy(css = "[class='woocommerce-error']>li")
    WebElement err_msg;

    // Method to click on login icon
    public void clickLoginicon() {
        reusable.clickOnElement(loginIcon);
    }

    // Method to enter login details
    public void enterDetails(String name, String pass) {
        reusable.setTextToInputField(uname, name);
        reusable.setTextToInputField(upassword, pass);    
    }

    // Method to click on login submit button
    public void clickSubmit() {
        reusable.clickOnElement(submit);
    }

    // Method to click on logout
    public void clickLogout() {
        reusable.clickOnElement(logout);
    }

    // Method to validate user
    public String validateUser() {
        return msg.getText();   
    }

    // Method to click on logout from My Account page
    public void clickMyAccountLogout() {
        reusable.clickOnElement(my_acct_logout);
    }

    // Method to validate login error message
    public WebElement validateLoginErrorMsg() {
        return err_msg;
    }
}
