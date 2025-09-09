package demowebshop.tricentis.fw;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


import java.util.List;

public class ShopHelper extends BaseHelper {
	public ShopHelper(WebDriver driver) {
		super(driver);
	}

	public boolean isItemAdded(String text) {
		List<WebElement> items = driver.findElements(By.cssSelector(".product-name"));
		for (WebElement item : items) {
			if (item.getText().contains(text))
				return true;
		}
		return false;
	}

	public int sizeOfItems() {
		if (isElementPresent(By.name("removefromcart"))){
			return driver.findElements(By.name("removefromcart")).size();

		}
		return 0;
	}

	public void addFictionBookToCart() {
		pause(1000);
		click(By.xpath("//a[@href='/books']"));
		pause(1000);
		click(By.xpath("//a[@href='/fiction']"));
		click(By.id("add-to-cart-button-45"));
		click(By.linkText("Shopping cart"));
	}

	public void deleteItemFromCart() {
		click(By.linkText("Shopping cart"));
		int sizeBefore = sizeOfItems();
		click(By.name("removefromcart"));
		click(By.name("updatecart"));
		int sizeAfter = sizeOfItems();
//		Assert.assertEquals(sizeAfter,sizeBefore-1);
	}
}
