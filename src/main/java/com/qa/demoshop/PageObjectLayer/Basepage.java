package com.qa.demoshop.PageObjectLayer;

import org.openqa.selenium.WebDriver;

import com.qa.demoshop.utilities.ElementActions;

public class Basepage {
	protected ElementActions elementActions;
	protected WebDriver driver;

	public Basepage(WebDriver driver) {
	    this.driver = driver;
	    elementActions = new ElementActions(driver);
	}
		
	}
