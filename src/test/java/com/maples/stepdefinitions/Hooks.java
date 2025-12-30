package com.maples.stepdefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.maples.utilities.FileIO;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class Hooks {
	public static WebDriver driver;
	public static Properties properties = FileIO.getProperties();
    private ExtentReports extent;
    private ExtentTest test;


    @Before
    public void openBrowser(){
        System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
	    ChromeOptions options = new ChromeOptions();
	    options.addArguments("--disable-notifications");
	    options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);
	     driver.manage().window().maximize(); 
	     driver.get(properties.getProperty("url"));
	     
	   //Initialize the Extent reports with the HTML reporter
			String repname = "CucumberReport" + getTimeStamp() + ".html";
			ExtentSparkReporter reporter = new ExtentSparkReporter(
					System.getProperty("user.dir") + "//CucumberReports//" + repname);
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			// Create a new test
			test = extent.createTest("MaplesFood");
    }
    public static String getTimeStamp() {
		return new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	}

    @After
    public void closeBrowser(Scenario scenario){
        if (scenario.isFailed()) {
           //Take the screenshot
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            //Add it to the report
            test.addScreenCaptureFromPath("data:image/png;base64," + Base64.getEncoder().encodeToString(screenshot));
        } else {
            //Take the screenshot
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            //Add it to the report
            test.addScreenCaptureFromPath("data:image/png;base64," + Base64.getEncoder().encodeToString(screenshot));
            test.pass("Test passed");
        }
        extent.flush();
        driver.quit();
    }

}

