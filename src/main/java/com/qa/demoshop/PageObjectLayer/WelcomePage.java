package com.qa.demoshop.PageObjectLayer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.qa.demoshop.exception.FrameWorkException;

public class WelcomePage extends Basepage{
	//Locator
	public By links(String linkName) {
		return By.xpath("//a[@href='/"+linkName+"']");
	}
	
	public By menuSelector(String menuName) {
		return By.xpath("//a[@href ='/"+ menuName +"'] ");
		
	}
	final private By logoutLink= By.xpath("//a[@href='/logout']");
	
	
	//constructor
	public WelcomePage(WebDriver driver) {
		super(driver);
	}
	//action methods
	public boolean linkVisiblityTest(String linkName) {
		return elementActions.checkElementDisplayed(links(linkName));
	}
	public Registerpage selectMenu(String menuName) {
		switch(menuName) {
		case "register":
			elementActions.doClick(menuSelector(menuName));
			return new Registerpage(driver);
			
	
			default:
				Reporter.log("Invalid module selected",true);
				throw new FrameWorkException("===invalid module passed======");
		}
	}
	public void doLogout() {
		elementActions.doClick(logoutLink);
	}
		
}