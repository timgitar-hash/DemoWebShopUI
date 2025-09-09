package demowebshop.tricentis.fw;

import demowebshop.tricentis.models.NewUser;
import demowebshop.tricentis.models.UserLogin;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class UserHelper extends BaseHelper {
	public UserHelper(WebDriver driver) {
		super(driver);
	}

	public void clickConfirmPassword(NewUser user) {
		click(By.cssSelector("label[for='ConfirmPassword']"));
		driver.findElement(By.cssSelector("#ConfirmPassword"))
				.sendKeys(user.getConfirmPassword());
	}

	public void clickLastNameFirstname(NewUser user) {
		type(By.name("FirstName"), user.getFirstName());
		click(By.cssSelector("label[for='LastName']"));
		driver.findElement(By.cssSelector("#LastName"))
				.sendKeys(user.getLastName());
	}

	public void clickOnRegButton() {
		click(By.name("register-button"));
	}

	public void fillRegisterLoginForm(UserLogin userLogin) {
		type(By.name("Email"), userLogin.getEmail());
		type(By.name("Password"), userLogin.getPassword());
	}

	public void clickOnRegLink() {
		click(By.cssSelector("[href='/register']"));
	}

	public boolean isSignOutPresent() {
		return isElementPresent(By.xpath("//a[@href='/logout']"));
	}

	public void clickOnLoginButtom() {
		click(By.cssSelector(".login-button"));
	}

	public void clickOnLogLink() {
		click(By.cssSelector("[href='/login']"));
	}

	public void newuserRegister() {
		String email = "timur.prof.tarasov+" + System.currentTimeMillis() + "@gmail.com";
		String pwd   = "19151227";

		NewUser user = new NewUser()
				.setFirstName("Timur")
				.setLastName("Tarasov")
				.setEmail(email)
				.setPassword(pwd)
				.setConfirmPassword(pwd);

		clickOnRegLink();
		fillRegisterForm(user);
		clickOnRegButton();

//		Assert.assertTrue(isSignOutPresent());
	}

	public void fillRegisterForm(NewUser user) {
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("FirstName")));

		type(By.id("FirstName"),        user.getFirstName());
		type(By.id("LastName"),         user.getLastName());
		type(By.id("Email"),            user.getEmail());
		type(By.id("Password"),         user.getPassword());
		type(By.id("ConfirmPassword"),  user.getConfirmPassword());
	}
}
