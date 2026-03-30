package com.qa.demoshop.PageObjectLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Registerpage extends Basepage {
	public By genderSelection(String genderName) {
		return By.xpath("//input[@id='gender-"+ genderName+"']");
	}
	private final By fnTf= By.id("FirstName");
	private final By lnTf= By.id("LastName");
	private final By emailTf= By.id("Email");
	private final By pswdTf = By.id("Password");
	private final By cmpswTf= By.id("ConfirmPassword");
	private final By registerbtn = By.id("register-button");
	private final By comMsg = By.xpath("//div[@class='result']");

	public Registerpage(WebDriver driver) {
		super(driver);
	}
	public void selectGender(String genderName) {
		elementActions.doClick(genderSelection(genderName));
	}
	public String createUser(String fn,String ln,String email,String psw) {
		elementActions.doEnterValue(fn,fnTf);
		elementActions.doEnterValue(ln,lnTf);
		elementActions.doEnterValue(email,emailTf);
		elementActions.doEnterValue(psw,pswdTf);
		elementActions.doEnterValue(psw,cmpswTf);
		elementActions.doClick(registerbtn);
		return elementActions.fetchElementText(comMsg);
	}
	

}