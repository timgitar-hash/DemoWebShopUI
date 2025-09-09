package demowebshop.tricentis.com;

import demowebshop.tricentis.models.UserLogin;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends TestBase {
	@Test
	public void loginPositiveTest(){
//
		app.getUser().clickOnLogLink();
		app.getUser().fillRegisterLoginForm(new UserLogin().setemail("timur.prof.tarfafsov@gmail.com").setPassword("19151227"));
		app.getUser().clickOnLoginButtom();
		Assert.assertTrue(app.getUser().isSignOutPresent());
	}

}
