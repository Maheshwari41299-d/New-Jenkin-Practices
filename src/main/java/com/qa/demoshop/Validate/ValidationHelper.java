package com.qa.demoshop.Validate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.qa.demoshop.exception.ElementException;

public class ValidationHelper {
	public  static void validateLocator(By locator, String methodName) {
		if(locator == null) {
			throw new ElementException("[validateLocator] the specified locator cannot be null"+locator+"used in method"+methodName);
		}
		if(methodName==null) {
			throw new ElementException("[validateLocator] the specified methodName cannot be null"+methodName+"used in method"+methodName);
		}
	}
	public static void validationElement(WebElement element,String methodName) {
		if(element == null) {
			throw new ElementException("[validateLocator] the specified element cannot be null"+element+"used in method"+methodName);
		}
		if(methodName == null) {
			throw new ElementException("[validateLocator] the specified methodName cannot be null"+methodName+"used in method"+methodName);
		}
		
	}
	public static void validateString(String value,String methodName) {
		if(value ==null) {
			throw new ElementException("[validateLocator] the specified value cannot be null\"+used in method\"+methodName");
		}
		if(methodName == null) {
			throw new ElementException("[validateLocator] the specified methodName cannot be null\"+used in method\"+methodName");
		}
	}

}
