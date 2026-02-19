import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class a {
public static void main(String[] args) {
	ChromeOptions option=new ChromeOptions();
	option.addArguments("--incognito");
	WebDriver driver=new ChromeDriver(option);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("admin123@email.com");
	driver.findElement(By.id("Password")).sendKeys("12345678");
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	driver.findElement(By.id("small-searchterms")).sendKeys("smartphone");
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	driver.findElement(By.xpath("(//input[@type='button'])[3]")).click();
	 String txt = driver.findElement(By.xpath("//p[@class='content']")).getText();
	 System.out.println(txt);
}
}
