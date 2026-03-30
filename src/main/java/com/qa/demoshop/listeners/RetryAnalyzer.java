package com.qa.demoshop.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
public class RetryAnalyzer implements IRetryAnalyzer{

	    private static int count = 0;
	    private static int maxTry = 2;

	    @Override
	    public boolean retry(ITestResult result){
	    	if(!result.isSuccess()) {
	        if (count < maxTry) {
	            count++;
	            result.setStatus(result.FAILURE);
	            return true; // retry again
	        }
	            else {
	            	result.setStatus(result.FAILURE);
	            }
	        }
	            else {
	            	result.setStatus(result.SUCCESS);
	            }
	        
	        return false; // stop retry
	    }
	}