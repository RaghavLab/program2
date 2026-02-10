package test;
import org.testng.Assert;
import org.testng.annotations.Test;

import login.User;



public class LoginTest {
	 @Test
	public void LoginValid() {
		Assert.assertEquals(User.validate("admin", "admin123"), "Login Succesfull");
	}
	 @Test
	public void WrongPassword() {
		Assert.assertEquals(User.validate("admin", "wrong"), "Login Failed");
	}
	 @Test
	public void WrongUsername() {
		Assert.assertEquals(User.validate("wrong", "admin123"), "Login Failed");
	}
}
