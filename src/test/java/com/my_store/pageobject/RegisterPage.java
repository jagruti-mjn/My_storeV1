package com.my_store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

	WebDriver driver;

	// Constructor
	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//h2[@class='title text-center'])[1]")
	WebElement registerPageconfirmation;

	@FindBy(id = "id_gender2")
	WebElement gender;

	@FindBy(id = "name")
	WebElement name;

	@FindBy(id = "email")
	WebElement email;

	@FindBy(id = "password")
	WebElement password;

	@FindBy(id = "first_name")
	WebElement firstName;

	@FindBy(id = "last_name")
	WebElement lastName;

	@FindBy(id = "company")
	WebElement company;

	@FindBy(id = "address1")
	WebElement address1;

	@FindBy(id = "address2")
	WebElement address2;

	@FindBy(id = "country")
	WebElement country;

	@FindBy(id = "zipcode")
	WebElement zipcode;

	@FindBy(id = "mobile_number")
	WebElement mobileNumber;

	@FindBy(xpath = "//button[text()='Create Account']")
	WebElement createAccountButton;

	// Calendar Elements
	@FindBy(id = "days")
	WebElement selectdays;

	@FindBy(id = "months")
	WebElement selectmonths;

	@FindBy(id = "years")
	WebElement selectyears;
	
	// State
	@FindBy(id = "state")
	WebElement txtState;

	// City
	@FindBy(id = "city")
	WebElement txtCity;
	@FindBy(xpath = "//b[text()='Account Created!']")
	WebElement accountCreatedMsg;
	@FindBy(xpath="//a[text()=' Signup / Login']")
	WebElement asingbtn;
	@FindBy(xpath=" //a[text()=' Logout']")
	WebElement logoubtn;

	// Enter State
	public void enterState(String state) {
	    txtState.clear();
	    txtState.sendKeys(state);
	}

	// Enter City
	public void enterCity(String city) {
	    txtCity.clear();
	    txtCity.sendKeys(city);
	}

	// Methods

	public void selectDays(String value) {
		Select select = new Select(selectdays);
		select.selectByVisibleText(value);
	}

	public void selectMonths(String value) {
		Select select = new Select(selectmonths);
		select.selectByVisibleText(value);
	}

	public void selectYears(String value) {
		Select select = new Select(selectyears);
		select.selectByVisibleText(value);
	}

	public void clickGender() {
		gender.click();
	}

	public void enterName(String value) {
		name.clear();
		name.sendKeys(value);
	}

	public void enterEmail(String value) {
		email.clear();
		email.sendKeys(value);
	}

	public void enterPassword(String value) {
		password.sendKeys(value);
	}

	public void enterFirstName(String value) {
		firstName.sendKeys(value);
	}

	public void enterLastName(String value) {
		lastName.sendKeys(value);
	}

	public void enterCompany(String value) {
		company.sendKeys(value);
	}

	public void enterAddress1(String value) {
		address1.sendKeys(value);
	}

	public void enterAddress2(String value) {
		address2.sendKeys(value);
	}

	public void selectCountry(String value) {
		Select select = new Select(country);
		select.selectByVisibleText(value);
	}

	public void enterZipCode(String value) {
		zipcode.sendKeys(value);
	}

	public void enterMobileNumber(String value) {
		mobileNumber.sendKeys(value);
	}

	public void clickCreateAccount() {
		createAccountButton.click();
	}

	public String VerifyregisterPageconfirmation() {
		return registerPageconfirmation.getText();

	}
	// Get Account Created text
	public String getAccountCreatedText() {
	    return accountCreatedMsg.getText();
	    
	  
}
	public void signupl() {
		asingbtn.click();
	}
	public void logout() {
		logoubtn.click();
	}
}