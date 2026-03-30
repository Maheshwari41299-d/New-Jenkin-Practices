package com.qa.demoshop.testcase;
import static org.testng.Assert.assertTrue;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.demoshop.base.BaseTest;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
@Listeners(ChainTestListener.class)
public class WelcomePageTest extends BaseTest{
	@Epic("srs_001")
	@Feature("WelcomePage")
	@Story("rigister_visibility")
	@Test
	public void registerVisible() {
		boolean flag= wp.linkVisiblityTest("register");
		assertTrue(flag);
		Reporter.log("registerLinkVisible",true);
	}
	@Epic("srs_001")
	@Feature("WelcomePage")
	@Story("login_visibility")
	@Test
	public void testName() throws Exception {
		
	}
	public void loginVisible() {
		boolean flag = wp.linkVisiblityTest("login");
		assertTrue(flag);
		Reporter.log("loginLinkVisible", true);
	}
	@Epic("srs_001")
	@Feature("WelcomePage")
	@Story("wishlist_visibility")
	@Test
	public void wishlistVisible() {
		boolean flag=wp.linkVisiblityTest("wishlist");
		assertTrue(flag);
		Reporter.log("wishlistLinkVisible", true);
	}
	

}
