package com.my_store.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {
	WebDriver ldriver;

	public homePage(WebDriver rdriver) {
		ldriver = rdriver;
		WebDriver driver;

		PageFactory.initElements(rdriver, this);

	}

	@FindBy(xpath = "//a[text()=' Products']")
	WebElement productlink;
	@FindBy(xpath = "(//a[text()='Add to cart'])[1]")
	WebElement product;

}
