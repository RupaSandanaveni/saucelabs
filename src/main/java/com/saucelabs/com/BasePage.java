package com.saucelabs.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	
	WebDriver driver;
	
	public BasePage(WebDriver driver) {
		 this.driver = driver;
	        PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//div[@class='login_logo']")
	WebElement txtSaucelab;
	
	public String verifySauceLabTxt(){
		return txtSaucelab.getText();
		
	}

}
