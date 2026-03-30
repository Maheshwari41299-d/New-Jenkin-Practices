package com.qa.demoshop.utilities;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.qa.demoshop.constand.FrameworkConstants;

public class WaitStrategy {

    private FluentWait<WebDriver> fw;

    public WaitStrategy(WebDriver driver) {
    	fw = new FluentWait<>(driver)
    	        .withTimeout(Duration.ofSeconds(FrameworkConstants.DEFAULT_WAIT_TIME))
    	        .pollingEvery(Duration.ofSeconds(FrameworkConstants.POLLING_WAIT_TIME));
    }

    public WebElement waitForPresence(By locator) {
        return fw.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public WebElement waitForVisibility(By locator) {
        return fw.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return fw.until(ExpectedConditions.elementToBeClickable(locator));
    }
}