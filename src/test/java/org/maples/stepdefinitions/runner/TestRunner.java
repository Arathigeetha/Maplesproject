package org.maples.stepdefinitions.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		    tags="@wishlist or @checkout",
			glue="com.maples.stepdefinitions",
			features =  "src\\test\\resources\\Features",
		    plugin= {"pretty",
							"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
							"timeline:test-output-thread/"}			
		)

public class TestRunner extends AbstractTestNGCucumberTests{

}
