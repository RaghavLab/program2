package login;
import java.util.ResourceBundle;

public class User {
	public static String validate(String username , String password) {
		if("admin".equals(username) && "admin123".equals(password)) {
			return "Login Succesfull";
		}
		return "Login Failed";
	}

}
