package org.maples.stepdefinitions.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    tags="@signup",
		glue="com.maples.stepdefinitions",
		features =  "src\\test\\resources\\Features\\SignUp.feature",
		plugin= {"pretty",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"timeline:test-output-thread/"}		
	)

public class TestRunnerSignup extends AbstractTestNGCucumberTests{

}
