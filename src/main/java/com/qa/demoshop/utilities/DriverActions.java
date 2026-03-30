package com.qa.demoshop.utilities;

import org.openqa.selenium.WebDriver;

public class DriverActions {
	
		protected  WebDriver driver;
		public DriverActions(WebDriver driver) {
			this.driver=driver;
		}
	
		public void enterUrl(String testUrl) {
			driver.get(testUrl);
		}
		public void closeBrowser() {
			driver.close();
		}
		public void terminateBrowser() {
			driver.quit();
		}
		public void maxBrowser() {
			driver.manage().window().maximize();
			}

	}

