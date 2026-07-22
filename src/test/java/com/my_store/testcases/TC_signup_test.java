package com.my_store.testcases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.my_store.pageobject.LoginPage;
import com.my_store.pageobject.RegisterPage;

public class TC_signup_test extends BaseClass {

	@Test(priority = 1)
	public void verifySignup() throws InterruptedException {


		LoginPage lp = new LoginPage(driver);

		// Generate unique email every execution
		String email = "amol" + System.currentTimeMillis() + "@gmail.com";

		lp.enterName("Amol Mahajan");
		lp.enterEmailID(email);
		lp.clickOnSignupButton();

		logger.info("Signup button clicked successfully.");

		Thread.sleep(3000);

		RegisterPage rp = new RegisterPage(driver);

		// Verify Registration Page

		String msg = rp.VerifyregisterPageconfirmation();
		Assert.assertEquals(msg, "ENTER ACCOUNT INFORMATION", "Registration page heading is incorrect.");

		logger.info("Registration page verified successfully.");
	}

	@Test(priority = 2, dependsOnMethods = "verifySignup")
	public void registerUser() throws InterruptedException {

		RegisterPage rp = new RegisterPage(driver);

		rp.clickGender();
		rp.enterPassword("12345");
		Thread.sleep(5000);
		rp.selectDays("3");
		rp.selectMonths("September");
		rp.selectYears("1998");
		Thread.sleep(5000);
		rp.enterFirstName("Amol");
		rp.enterLastName("Mahajan");

		rp.enterCompany("TCS");

		rp.enterAddress1("At Post Walkheda");
		rp.enterAddress2("At Post Wade");

		rp.selectCountry("India");

		rp.enterState("Maharashtra");
		rp.enterCity("Mumbai");

		rp.enterZipCode("411033");

		rp.enterMobileNumber("9876543210");
		Thread.sleep(2000);
		scrollToBottom();
		rp.clickCreateAccount();
		Thread.sleep(20000);
		logger.info("Registration completed successfully.");

		String actualText = rp.getAccountCreatedText();
		String expectedText = "ACCOUNT CREATED!";
		Assert.assertEquals(actualText, expectedText,
		        "Account Created text verification.");
		rp.signupl();
		rp.logout()
		;		Thread.sleep(10000);

	}
	@Test(priority = 3, dependsOnMethods = "registerUser")

	public void verifyLogin() throws InterruptedException {
		LoginPage lp = new LoginPage(driver);
		Thread.sleep(100);
        lp.entereMail("jagruti@123");		Thread.sleep(2000);

		lp.enterPassword("123");
		lp.submitBtn();
		logger.info("login completed successfully.");

	
	}

}