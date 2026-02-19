package com.tricentics.pom;



import java.security.PublicKey;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(linkText = "Log out")
	private WebElement logoutbtn ;

	@FindBy(className ="search-box-text")
	private WebElement searchbox;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement seacrhBtn;
	
	@FindBy(partialLinkText = "Apparel & Shoes")
	private WebElement ApparelShoes;
	
   public HomePage(WebDriver driver) {
	PageFactory.initElements(driver,this );
	
}
public void setseachbox() {
	searchbox.sendKeys("Smartphone");
}
public void setsearchbtn() {
	seacrhBtn.click();
}
   
public void setHomepage() {
logoutbtn.click();	

public void  apparel() {
	ApparelShoes.click();
}



}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}