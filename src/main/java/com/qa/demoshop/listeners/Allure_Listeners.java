package com.qa.demoshop.listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.demoshop.factory.BrowserManager;

import io.qameta.allure.Attachment;

public class Allure_Listeners implements ITestListener {
	public String getTestMethodName(ITestResult result) {
		return result.getMethod().getConstructorOrMethod().getName();
	}
	@Attachment(value ="Page Screenshot", type ="image/png")
	public byte[] getScreenshotBytes(WebDriver driver) {
		TakesScreenshot ts =(TakesScreenshot)driver;
		return ts.getScreenshotAs(OutputType.BYTES);
	}
	@Attachment(value ="{0}", type ="text/plain")
	public String getTextLog(String msg) {
		return msg;
	}
    @Attachment(value ="{0}",type ="text/html")
    public String getHtmlLog(String html) {
    return html;
    }
    public void onStart(ITestContext context) {
    	System.out.println("I have started with suite execution:"+ context.getName());
    }
    public void onFinish(ITestContext context) {
    System.out.println("I have finished with suite execution:"+ context.getName());
    }
    public void onTestStart(ITestResult result) {
    	System.out.println("I started with testcase execution:"+ result.getName());
    }
    public void onTestSuccess(ITestResult result) {
    	System.out.println("I Successfully finished testcase execution:"+ result.getName());
    }
    public void onTestFailure(ITestResult result) {
    	System.out.println("Testcase execution have been failed:"+ result.getName());
    	if(BrowserManager.getDriver()instanceof WebDriver) {
			getScreenshotBytes((WebDriver) BrowserManager.getDriver());
			System.out.println("Test menthod failed and screenshot captured for:"+ result.getName());
		}
    	 getTextLog(getTestMethodName(result)+"method failed and screenshot captured for:"+ result.getName());
    }
    public void onTestSkipped(ITestResult result) {
    	System.out.println("Testcase execution has been skipped:"+ result.getName());
    }
}