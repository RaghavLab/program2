package test;
import org.testng.Assert;
import org.testng.annotations.Test;

import login.User;



public class LoginTest {
	public void LoginValid() {
		Assert.assertEquals(User.validate("admin", "admin123"), "Login Succesfull");
	}
	public void WrongPassword() {
		Assert.assertEquals(User.validate("admin", "wrong"), "Login Failed");
	}
	public void WrongUsername() {
		Assert.assertEquals(User.validate("wrong", "admin123"), "Login Failed");
	}
}
