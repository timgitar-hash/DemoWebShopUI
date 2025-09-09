package demowebshop.tricentis.fw;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class ApplicationManager  {
	WebDriver driver;
	 public UserHelper user;
	 public ShopHelper shop;




	public void init() {
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		user = new UserHelper(driver);
		shop = new ShopHelper(driver);


	}

	public void stop() {
		driver.quit();
	}



	public ShopHelper getShop() {
		return shop;
	}

	public UserHelper getUser() {
		return user;
	}
}
