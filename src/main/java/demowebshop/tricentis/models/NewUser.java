package demowebshop.tricentis.models;

public class NewUser {
	String lastName;
	String firstName;
	String email;
	String password;
	String confirmPassword;

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public String getPassword() {
		return password;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public NewUser setLastName(String lastName) {
		this.lastName = lastName;
		return this;
	}

	public NewUser setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
		return this;
	}

	public NewUser setPassword(String password) {
		this.password = password;
		return this;
	}

	public NewUser setFirstName(String firstName) {
		this.firstName = firstName;
		return this;
	}

	public String getEmail() {
		return email;
	}

	public NewUser setEmail(String email) {
		this.email = email;
		return this;
	}
}