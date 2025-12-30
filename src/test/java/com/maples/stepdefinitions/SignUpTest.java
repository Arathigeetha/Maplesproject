package com.maples.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import com.maples.pom.SignUpPom;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignUpTest {
    public WebDriver driver = Hooks.driver;
    public WebDriverWait wait;
    public SignUpPom signup;

    // Constructor initializing SignUpPom and WebDriverWait
    public SignUpTest() {
       signup = new SignUpPom(driver);
       wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    // Step definition for navigating to the registration page
    @Given("I navigate to the registration page")
    public void i_navigate_to_the_registration_page() {
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/");
        assertEquals(driver.getTitle(), "Buy Frozen Food Online: Order Heat & Eat Fresh Vegetarian, Chicken & Meat Products - Maples Food");
    }

    // Step definition for clicking on the Sign Up link
    @When("I click on the Sign Up link")
    public void i_click_on_the_sign_up_link() {
        signup.clickSignUp();
        assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/my-account/");
    }

    // Step definition for entering email
    @When("I enter email {string}")
    public void i_enter_email(String string) {
        signup.enterEmail(string);
    }

    // Step definition for clicking on the Register button
    @When("I click on the Register button")
    public void i_click_on_the_register_button() {
       signup.clickRegister();
    }

    // Step definition for verifying the display of username
    @Then("I should see my username displayed")
    public void i_should_see_my_username_displayed() {
       assertEquals(true, signup.validateUserName().isDisplayed());
       assertEquals(driver.getCurrentUrl(), "https://maplesfood.com/my-account/");
    }

    // Step definition for verifying the error message
    @Then("I should see an error message")
    public void i_should_see_an_error_message() {
       assertEquals(true, signup.validateErrorMessage().contains("Error"));    
    }
}
