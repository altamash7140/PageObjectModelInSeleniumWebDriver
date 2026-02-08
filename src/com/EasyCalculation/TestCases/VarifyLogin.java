package com.EasyCalculation.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.EasyCalculation.pages.LoginEasyCal;

import library.Reusability;
import utility.Helper;

public class VarifyLogin {
	public WebDriver driver;
	@Test
	public void checkValidUser() {
		WebDriver driver = Helper.startBrowser("chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
		
		Reusability.capturedScreenShot(driver, "Step 1. Login to Easy Calculation Application");
		
		LoginEasyCal loginPageEasyCal = PageFactory.initElements(driver, LoginEasyCal.class);
		loginPageEasyCal.login_EasyCal("9740673180", "raghubn@123");
		
		Reusability.capturedScreenShot(driver, "Logout from the Application");
	}
}
