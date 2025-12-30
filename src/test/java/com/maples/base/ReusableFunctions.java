package com.maples.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.maples.utilities.FileIO;

public class ReusableFunctions {
	public static WebDriver driver;
	private static WebDriverWait wait;
	public static Properties properties;
	public static String browser_choice;

	public ReusableFunctions(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		properties = FileIO.getProperties();
	}

	/********* Report fail Test **********/
	public static void reportFail(String message) {
		Assert.fail("Testcase Failed: " + message);
	}

	/********** Method to invoke a browser based on properties **********/
	public static WebDriver invokeBrowser() {
		if (properties == null) {
			properties = FileIO.getProperties();
		}
		browser_choice = properties.getProperty("browser");
		try {
			if (browser_choice.equalsIgnoreCase("chrome")) {
				driver = DriverSetup.invokeChromeBrowser();
			} else if (browser_choice.equalsIgnoreCase("edge")) {
				driver = DriverSetup.invokeEdgeBrowser();
			} else {
				throw new Exception("Invalid browser name provided in property file");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return driver;
	}

	/********** open website *********/
	public void openWebsite(String url) {
		try {
			driver.get(properties.getProperty(url));
		} catch (Exception e) {
			reportFail(e.getMessage());
		}
	}

	/********** wait for the element to display on the page *********/
	public void waitForElementToDisplay(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	/********** set text to any input field *********/
	public void setTextToInputField(WebElement element, String text) {
		waitForElementToDisplay(element);
		element.clear();
		element.sendKeys(text);
	}

	/********** click on any element *********/
	public void clickOnElement(WebElement element) {
		element.click();
	}

	public static void takeScreenShot(String filepath) {
		TakesScreenshot takeScreenShot = (TakesScreenshot) driver;
		File srcFile = takeScreenShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File(filepath);
		try {
			FileUtils.copyFile(srcFile, destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/********** method to apply delay for few seconds **********/
	public static void delay(int seconds) {
		try {
			Thread.sleep(seconds);
		} catch (InterruptedException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	/********** method to hover over an element **********/
	public void mouseHover(WebElement element) {
		Actions actions = new Actions(driver);
		actions.moveToElement(element).build().perform();
	}

	/************** Click on element with JavaScript ****************/
	public static void clickJS(WebElement element) {
		try {

			// Wait for the element to be visible and clickable
			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element));

			// Scroll the element into view
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

			// Click the element using JavaScript
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			e.printStackTrace();
			reportFail(e.getMessage());
		}
	}

	/************** Scroll on element with JavaScript ****************/
	public void scrollToElement(final WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}

}
