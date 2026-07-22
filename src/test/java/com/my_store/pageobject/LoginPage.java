package com.my_store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	// Constructor
	public LoginPage(WebDriver driver) {
	
		this.driver=driver ;
		PageFactory.initElements(driver, this);
	}

	

	@FindBy(xpath = "(//input[@type='email'])[1]")
	WebElement inputemail;
	
	@FindBy(xpath = "(//input[@type='password'])[1]")
	WebElement inputpassword;
	
	@FindBy(xpath = "//button[text()='Login']")
	WebElement submitbtn;
	
	
	//SignUp Page
	
	@FindBy(xpath = "(//input[@type='email'])[2]")
	WebElement signUpEmail;
	
	@FindBy(xpath = "(//input[@type='text'])[1]")
	WebElement singupname;
	
	
	@FindBy(xpath = "//button[text()='Signup']")
	WebElement signupButton;
	
	public void clickOnSignupButton() {
	    signupButton.click();
	}

	public void enterName(String name)
	{
		singupname.sendKeys(name);
		
	}
	
	public void enterEmailID(String SignUpemail)
	{
		signUpEmail.sendKeys(SignUpemail);
		
	}
	
	public void entereMail(String Loginemails) {
		inputemail.click();
		inputemail.sendKeys(Loginemails);
	}

	public void enterPassword(String password) {
		inputpassword.sendKeys(password);
	}

	public void submitBtn() {
		submitbtn.click();
	}
	public void generateEmail() {

	    String email = "amol" + System.currentTimeMillis() + "@gmail.com";
	    signUpEmail.sendKeys(email);
	}

	

}
