package demowebshop.tricentis.fw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseHelper {

		protected WebDriver driver;

		public BaseHelper(WebDriver driver) {
			this.driver = driver;
		}
	public boolean isElementPresent(By locator) {
		return driver.findElements(locator).size() > 0;

	}

	public void type(By locator, String text) {
		click(locator);
		driver.findElement(locator).sendKeys(text);
	}

	public void click(By locator) {
		WebElement element = waitForElementClickable(locator, 10);
		driver.findElement(locator).click();
	}

	public void pause(int millis) {
		try {
			Thread.sleep(millis);
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	public WebElement waitForElementClickable(By locator, int timeOutInSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSeconds));
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public boolean isWelcomeComponentPresent() {
		return isElementPresent(By.cssSelector("h2.topic-html-content-header"));
	}
}
