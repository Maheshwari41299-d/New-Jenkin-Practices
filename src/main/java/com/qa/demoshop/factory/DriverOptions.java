package com.qa.demoshop.factory;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverOptions {
	public static ChromeOptions getChromeOptions(Boolean headLess, Boolean incognito) {
		ChromeOptions opt = new ChromeOptions();
		if(headLess) {
			opt.addArguments("---headLess");
		}
		if(incognito) {
			opt.addArguments("--incognito");
		}
		return opt;
	}
	public static FirefoxOptions getFirefoxOptions(Boolean headLess, Boolean incognito) {
		FirefoxOptions opt= new FirefoxOptions();
		if(headLess) {
			opt.addArguments("--headLess");
		}
		if(incognito) {
			opt.addArguments("--incognito");
		}
		return opt;
	}
	public static EdgeOptions getEdgeOptions(Boolean headLess,Boolean incognito) {
		EdgeOptions opt = new EdgeOptions();
		if(headLess) {
			opt.addArguments("--headLess");
		}
		if(incognito) {
			opt.addArguments("--incognito");
		}
		return opt;
	}

}
