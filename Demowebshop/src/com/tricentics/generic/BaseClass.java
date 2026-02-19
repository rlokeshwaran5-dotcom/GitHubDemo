package com.tricentics.generic;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.tricentics.pom.DashBoardPage;
import com.tricentics.pom.HomePage;
import com.tricentics.pom.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	public FileLib f=new FileLib();
	
	@BeforeTest
	public void openBrower() throws IOException
	{
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--incognito");
		driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = f.readPropertyData("url");
		driver.get(url);
	}
	
	@BeforeMethod
	public void login() throws IOException 
	{
		DashBoardPage d= new DashBoardPage(driver);
		d.setLoginBtn();
		//driver.findElement(By.linkText("Log in")).click();
		LoginPage l= new LoginPage(driver);
		String email = f.readPropertyData("email");
		String pwd = f.readPropertyData("pwd");
		l.setLogin(email,pwd);
		//driver.findElement(By.id("Email")).sendKeys("admin123@email.com");
		//driver.findElement(By.id("Password")).sendKeys("12345678");
		//driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
	}
	
	@AfterMethod
	public void logout()
	{
		HomePage h =  new HomePage( driver);
		h.setHomepage();
        // driver.findElement(By.linkText("Log out")).click();
	}
	
	@AfterTest
	public void closeBroser()
	{
		driver.quit();
	}

}
