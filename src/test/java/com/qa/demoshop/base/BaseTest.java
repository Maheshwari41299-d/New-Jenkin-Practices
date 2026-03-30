package com.qa.demoshop.base;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.demoshop.PageObjectLayer.Registerpage;
import com.qa.demoshop.PageObjectLayer.WelcomePage;
import com.qa.demoshop.factory.BrowserManager;
import com.qa.demoshop.utilities.CaptureScreenShot;
import com.qa.demoshop.utilities.DriverActions;
import com.qa.demoshop.utilities.FakaDataGenerator;
import com.qa.demoshop.utilities.ReadConfigData;

public class BaseTest {

    protected WebDriver driver;
    private BrowserManager manager;
    protected DriverActions driverActions;
    protected Registerpage rp;
    protected ReadConfigData rcd;
    protected FakaDataGenerator dataGen;
    protected WelcomePage wp;
    
    private static final Logger Logger= LogManager.getLogger(BaseTest.class); 
    
    @Parameters({"browserNamexml","headlessmodexml","privatemodexml"})
    @BeforeClass
    public void launchBrowser(@Optional("chrome") String browserNamexml, @Optional ("true") String headlessmodexml, @Optional ("true")String privatemodexml) throws IOException {
    	    String headlessmode;
			Logger.info("Launching the browser"+browserNamexml+"with headless mode"+headlessmodexml+"and private mode as"+ privatemodexml+"");
        rcd = new ReadConfigData();
        manager =new BrowserManager();
        String browser= System.getProperty("browser",browserNamexml);
        String headless= System.getProperty("headless",headlessmodexml);
        String incognito = System.getProperty("incognito",privatemodexml);
        if(browserNamexml != null) {
        	rcd.prop.setProperty("browsername",browserNamexml);
        }
        if(headlessmodexml !=null) {
        	rcd.prop.setProperty("headless",headlessmodexml);
        }
        if(privatemodexml != null) {
        	rcd.prop.setProperty("incognito",privatemodexml);
        }
        boolean headLessValue = Boolean.parseBoolean(rcd.getProperty("headless"));
        boolean incognitoValue = Boolean.parseBoolean(rcd.getProperty("incognito"));
        manager = new BrowserManager();
        driver = manager.launchBrowser(rcd.getProperty("browsername"),headLessValue,incognitoValue);
        driverActions = new DriverActions(driver);
        driverActions.maxBrowser();
        driverActions.enterUrl(rcd.getProperty("testUrl"));
        wp = new WelcomePage(driver);
       
    } 
    @AfterMethod
    public void attachScreenshot(ITestResult result) {
    	if (!result.isSuccess()) {
    		Logger.info("The Screenshot is being captured for method"+ result.getName());
    		 ChainTestListener.embed(CaptureScreenShot.getScreenshot(driver),"image/png");
    	}
    }
    public void logout() {
    	Logger.info("Close the Application");
    	wp.doLogout();
    }

    @AfterClass(enabled = true)
    public void tearDown() throws InterruptedException{
    	Logger.info("Closed browser after logut validation");
        driverActions.closeBrowser();
    }
}