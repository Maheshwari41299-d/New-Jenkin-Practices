package com.qa.demoshop.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.demoshop.Validate.ValidationHelper;
import com.qa.demoshop.exception.ElementException;

import java.time.Duration;

public class ElementActions extends BaseUtility {

    public ElementActions(WebDriver driver) {
        super(driver);
    }

    // Get Element
    public WebElement getElement(By locator) {
    	return ws.waitForVisibility(locator);
    }

    // Click Action
    public void doClick(By locator) {
    ValidationHelper.validateLocator(locator,"doclick");
    try {
    	ws.waitForClickable(locator).click();	
    }
    catch(Exception e) {
    	throw new ElementException("[doClick]the specified locator"+locator+"is not matching with any element in a webpage");
    	}
   }
    // Clear Action
    public void doClear(By locator) {
        ValidationHelper.validateLocator(locator, "doClear");
        try{
        	getElement(locator).clear();
        }
        catch(Exception e){
        	throw new ElementException("[doclear]the specified locator"+locator+"is not matching with any element in a webpage");
        	
        }
    }

    // SendKeys Action
    public void doEnterValue(String value, By locator) {
    	    ValidationHelper.validateLocator(locator,"doEnterValue");
    	    ValidationHelper.validateString(value,"doEnterValue");
        
        try {
        	doClear(locator);
        	getElement(locator).sendKeys(value);
        }
        catch(Exception e) {
        	 throw new ElementException("[doEnterValue]the specified locator"+locator+ "is not matching with any element in a webpage");
        }
    }

    public boolean checkElementDisplayed(By locator) {
    	ValidationHelper.validateLocator(locator,"checkElementDisplayed");
    	try {
        return getElement(locator).isDisplayed();
    }
    	catch(Exception e){
    		throw new ElementException("[checkElementDisplayed]the specified locator"+locator+ "is not matching with any element in a webpage");
    	}
    }

	public boolean checkelementEnabled(By locator) {
		ValidationHelper.validateLocator(locator, "checkelementEnabled");
		try {
			return getElement(locator).isEnabled();
		}
		catch(Exception e) {
			throw new ElementException("[checkelementEnabled]the specified locator"+locator+"is not matching with any element in a webpage");
		}
	}
	
    public boolean checkelementSelected(By locator) {
		ValidationHelper.validateLocator(locator, "checkelementSelected");
        try {
        	return getElement(locator).isSelected();
        }
        catch(Exception e) {
        	throw new ElementException("[checkelementSelected]the specified locator"+locator+"is not matching with any element in a webpage");
        }
		
    }
    public String fetchElementText(By locator) {
		ValidationHelper.validateLocator(locator, "fetchElementText");
        try {
        	return getElement(locator).getText();
        }
        catch(Exception e) {
        	throw new ElementException("[fetchElementText]the specified locator"+locator+"is not matching with any element in a webpage");
        	}
		
    }
    public String fetchElementAttribute(By locator, String an) {
		ValidationHelper.validateLocator(locator, "fetchElementAttribute");
        try {
        	return getElement(locator).getAttribute(an);
        }
        catch(Exception e) {
        	throw new ElementException("[fetchElementAttribute]the specified locator"+locator+"is not matching with any element in a webpage");

        }
		
    }
		
	}