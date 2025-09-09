package demowebshop.tricentis.com;

import demowebshop.tricentis.models.UserLogin;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddItem extends TestBase{

	@BeforeMethod
	public void preCondition (){
		app.getUser().clickOnLogLink();
		app.getUser().fillRegisterLoginForm(new UserLogin().setemail("timur.prof.tarfafsov@gmail.com").setPassword("19151227"));
		app.getUser().clickOnLoginButtom();
	}
	@Test
	public void addToCart (){
		app.getShop().addFictionBookToCart();
		Assert.assertTrue(app.getShop().isItemAdded("Fiction"));


	}

	@AfterMethod
	public void deleteFromCart (){
		app.getShop().deleteItemFromCart();
	}

}
