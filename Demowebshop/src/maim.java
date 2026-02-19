import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;


public class maim {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--incognito");Thread.sleep(2000);
		WebDriver driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys("admin123@email.com");Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys("12345678");Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Apparel & Shoes")).click();//apperal and shoes link
		driver.findElement(By.linkText("Blue and green Sneaker")).click();//shoeLink
		WebElement dropdown = driver.findElement(By.id("product_attribute_28_7_10"));Thread.sleep(2000);
		Select s=new Select(dropdown);
		s.selectByContainsVisibleText("9");Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='color'])[3]")).click();//color
		driver.findElement(By.className("add-to-wishlist-button")).click();//addtowishlistbtn
		String txt = driver.findElement(By.xpath("//p[@class='content']")).getText();Thread.sleep(2000);
		System.out.println(txt);
		driver.findElement(By.linkText("Wishlist")).click();Thread.sleep(2000);
		List<WebElement> checkbx = driver.findElements(By.xpath("(//h1[contains(text(),'Wishlist')]/following::tbody/tr/td/input)[1]"));
		for(WebElement ch:checkbx)
		{
			ch.click();
		}
		driver.findElement(By.className("update-wishlist-button")).click();
		driver.quit();

	}


	 }

