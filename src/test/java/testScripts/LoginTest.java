package testScripts;

import org.testng.annotations.Test;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;


public class LoginTest extends BaseClass {
	
	@Test(description = "Verify successful login with valid credentials")
	public void loginToEthihad() throws InterruptedException {
		System.out.println("after login");
		//Assert.fail();
		Thread.sleep(20000);
	}

}
