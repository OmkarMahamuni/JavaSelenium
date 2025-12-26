import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class greenKart {

	public static void main (String[] args) throws InterruptedException
	{
		System.getProperty("webdriver.chrome.driver","C:/Selenium/Drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
		
		//Implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	
	String[] itemsNeeded = { "Brocolli","Beetroot","Mushroom","Banana"};

		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		Thread.sleep(3000);	
		
		addItems(driver,itemsNeeded);
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//div/button[text()='PROCEED TO CHECKOUT']")).click();
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
			
	//Explicit wait
				WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
				w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));
		
		
		System.out.println(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());
		
		
		
	}
	
	public static void addItems(WebDriver driver,String[] itemsNeeded) throws InterruptedException
	{
		int j=0;
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		
		for (int i = 0; i<products.size();i++)
		{
//			Thread.sleep(3000);
			String[] name = products.get(i).getText().split("-");
			String formatted = name[0].trim();
			
			
			//format to get the actual vegetable name
			//convert array to arrayList for easy search
			//check whether name you extracted is present in arrayList or not - 
			
			List itemsNeededList = Arrays.asList(itemsNeeded);
			
		
			if (itemsNeededList.contains(formatted))
			{
				j++;
				
				driver.findElements(By.cssSelector("div[class='product-action']")).get(i).click();
				
				if (j==5)
					{
					break;
					}
				
				
			}
		
		
		}
	}
	
}