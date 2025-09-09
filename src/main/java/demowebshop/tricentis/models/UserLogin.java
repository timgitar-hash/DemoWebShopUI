package demowebshop.tricentis.models;

public class UserLogin {
	String email;
	String password;

	public String getEmail() {
		return email;
	}

	public UserLogin  setemail(String email) {
		this.email = email;
		return this;
	}

	public String getPassword() {
		return password;
	}

	public UserLogin  setPassword(String password) {
		this.password = password;
		return this;
	}
}