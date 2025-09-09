package demowebshop.tricentis.com;

import org.testng.annotations.Test;

public class CreatAccountTests extends TestBase {
	@Test
	public void newUserRegPosTest() {
		app.getUser().newuserRegister();
	}

}


