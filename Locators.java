import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		//implicit wait - 
		
		System.setProperty("webdriver.chrome.driver", "C:/Selenium/Drivers/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		driver.findElement(By.id("inputUsername")).sendKeys("omkar");
		
		driver.findElement(By.name("inputPassword")).sendKeys("Test@1234");
		
		driver.findElement(By.className("signInBtn")).click(); 
		
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Rohit");
		
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("rohit@rsa.com");
		
		driver.findElement(By.cssSelector("input[placeholder='Email']")).clear();
		System.out.println("Email has been removed");
		
		driver.findElement(By.cssSelector("input[type='Text']:nth-child(3)")).sendKeys("rohitsharma45@ind.com");
		
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9012121212");
		
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		driver.findElement(By.cssSelector(".infoMsg")).getText();
		
		System.out.println("The Locators are completed");
		
		
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		
		driver.findElement(By.id("chkboxOne")).click();
		
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		
	
	}
	
}
