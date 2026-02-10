package elementos;

import org.openqa.selenium.By;

public class Elementos {

	private By username = By.xpath("//input[@id='user-name']");
	private By password = By.xpath("//input[@name='password']");
	private By login = By.xpath("//input[@id='login-button']");
	private By homeTxt = By.xpath("//input[@data-test='title']");

	public By getUsername() {
		return username;
	}

	public By getLogin() {
		return login;
	}

	public By getPassword() {
		return password;
	}

	public By getHomeTxt() {
		return homeTxt;
	}
	
	
	
	
}
