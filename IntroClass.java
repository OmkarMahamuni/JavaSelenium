import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IntroClass {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:/Selenium/Drivers/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		System.out.println("Browser has Opened");
		driver.get("http://www.rahulshettyacademy.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
//		driver.close();
//		driver.quit();
	}

}
