package com.qa.demoshop.factory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import com.qa.demoshop.errors.ErrorMessages;
import com.qa.demoshop.exception.FrameWorkException;

public class BrowserManager {

    static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<WebDriver>();

    public WebDriver launchBrowser(String browserName, boolean headLessValue, boolean incognitoValue) {

        switch (browserName.toLowerCase().trim()) {

        case "chrome":
        	ChromeOptions copt= DriverOptions.getChromeOptions(false, true);
        			threadDriver.set(new ChromeDriver(copt));
            break;

        case "firefox":
        	FirefoxOptions fpt= DriverOptions.getFirefoxOptions(true, true);
        	threadDriver.set(new FirefoxDriver(fpt));
        	
            break;

        case "edge":
        	EdgeOptions eopt= DriverOptions.getEdgeOptions(true, true);
        	threadDriver.set(new EdgeDriver(eopt));
            break;

        default:
            throw new FrameWorkException(ErrorMessages.browserInvalidMsg);
        }

        return getDriver();
    }

    public static WebDriver getDriver() {
        return threadDriver.get();
    }

}