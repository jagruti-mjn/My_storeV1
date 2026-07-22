package com.my_store.testcases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import com.my_store.pageobject.LoginPage;
import com.my_store.pageobject.RegisterPage;
import com.my_store.utilities.XLUtility;

public class TC_excel_test extends BaseClass {

	@Test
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

	@Test(dependsOnMethods = "verifySignup")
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
		rp.logout();
	}
	@Test(dataProvider = "LoginDataProvider", dependsOnMethods = "registerUser")
	public void verifyLogin(String email, String password) {

	    LoginPage lp = new LoginPage(driver);

	    lp.entereMail(email);
	    lp.enterPassword(password);
	    lp.submitBtn();		
	    logger.info("Registration completed successfully.");

	}

	
	
	@DataProvider(name = "LoginDataProvider")
	public String [][] LoginDataProvider() {
		String filePath = "C:\\Users\\Amol mahajan\\eclipse-workspace\\My_storeV1\\exceldata\\jagu123.xlsx";
		System.out.println(filePath);	
		int TTr=XLUtility.getRowCount(filePath, "jagu123");
		int TTc = XLUtility.getColumnCount(filePath, "jagu123", 0);
		
		if (TTr <= 1) {
		    throw new RuntimeException("No test data found in Excel.");
		}

		String data[][] = new String[TTr - 1][TTc];
		for (int i = 1; i < TTr; i++) {
	        for (int j = 0; j < TTc; j++) {
	            data[i - 1][j] = XLUtility.getCellValue(filePath, "jagu123", i, j);
	        }
	    }

	    return data;
	}
	
}