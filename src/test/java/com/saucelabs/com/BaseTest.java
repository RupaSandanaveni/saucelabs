package com.saucelabs.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	WebDriver driver ;
	BasePage page;
	
	@BeforeTest
	public void invokeBroser() {
	 driver = new ChromeDriver();
	 page = new BasePage(driver);
	}
	
	@Test
	public void loginSauceLabs() {
		 driver.manage().window().maximize();
	     driver.get("https://www.saucedemo.com/");
	     
	     Assert.assertEquals(page.verifySauceLabTxt(), "Swag Labs");
	}
	
	
	

}
