package com.qa.demoshop.testcase;
import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.demoshop.base.BaseTest;
import com.qa.demoshop.testdata.UserCreationData;
import com.qa.demoshop.utilities.FakaDataGenerator;
@Listeners(ChainTestListener.class)
public class RegisterPageTest2 extends BaseTest {
	@BeforeMethod
	public void precondition() {
		rp = wp. selectMenu("register");
		
	}
	@Test(dataProvider="userData", dataProviderClass =UserCreationData.class,invocationCount =2)
	public void doRegister(String fn, String ln,String email, String psw) {
		rp.selectGender("male");
		//String msg = rp.createUser(dataGen.getFakeFirstName(),dataGen.getFakeLastName(),dataGen.getFakeEmail(),dataGen.getFakePassword());
		String msg = rp.createUser(fn, ln, email, psw);
		assertEquals(msg,"Your registration completed");
		Reporter.log("Assert successful user created",true);//testng reporter
		ChainTestListener.log("Assert successful user created");// Chaintest reporter
		Assert.fail();
		logout();
	}

}
