package tricentis;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class comsmartphone {
	@FindBy(xpath = "//input[@type='button'])[3]")
	private WebElement phone;
	
	@FindBy(xpath = "//p[@class='content']")
	private WebElement addto;
	
    public comsmartphone(WebDriver driver) {
    
    	PageFactory.initElements(driver, this);
    	
    }
    
    public void setphone() {
		phone.click();
	}
public void text() {
	addto.getText();
}
}
