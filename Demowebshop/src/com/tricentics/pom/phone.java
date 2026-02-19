package com.tricentics.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;




public class phone  {

	
	@FindBy(xpath = "//input[@type='button'])[3]")
	private WebElement phone;
	


	@FindBy(xpath = "//p[contains(text(),'The product has been added ')] ")
	 private WebElement text;
	
	 
    public phone(WebDriver driver) {
    
    	PageFactory.initElements(driver, this);
    	
    }
    
    public void setphone() {
		phone.click();
	}
public void text() {
	String now = text.getText();
	Reporter.log(now);
}
}

