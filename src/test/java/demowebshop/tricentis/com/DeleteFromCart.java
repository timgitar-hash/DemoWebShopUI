package demowebshop.tricentis.com;

import demowebshop.tricentis.models.UserLogin;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DeleteFromCart extends TestBase{
	@BeforeMethod
	public void preconditionDelete (){
		app.getUser().clickOnLogLink();
		app.getUser().fillRegisterLoginForm(new UserLogin().setemail("timur.prof.tarfafsov@gmail.com").setPassword("19151227"));
		app.getUser().clickOnLoginButtom();
		app.getShop().addFictionBookToCart();
	}
	@Test
	public void deleteFromCartTest (){
		app.getShop().deleteItemFromCart();

	}
}
