package com.tricentics.pom;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy(id="Email")
private  WebElement emailtbx;

@FindBy(id="Password")
private WebElement pwdtbx;

@FindBy(xpath = "//input[@value='Log in']")
private WebElement login;

public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver ,this );
	
}

public void setLogin(String email,String pwd) {
	emailtbx.sendKeys(email);
	pwdtbx.sendKeys(pwd);
	login.click();
}





}
