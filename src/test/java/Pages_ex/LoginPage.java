package Pages_ex;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	private final String url="https://www.saucedemo.com/";
	
	
	//Locators
	private By usernameField=By.id("user-name");
	private By passwordField=By.id("password");
	private By loginButton=By.id("login-button");
	private By errorMessage=By.cssSelector("h3[data-test='error']");
	public String getErrorMessage() {
		return driver.findElement(errorMessage).getText();
		
	}
	
	
	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//Navigate to LogIn Page
	public void navigateTo() {
			driver.get(url);
		
	}
	
	//Perform Login Action
		public void login(String username, String password) throws InterruptedException {
			driver.findElement(usernameField).sendKeys(username);
			Thread.sleep(3000);
			driver.findElement(passwordField).sendKeys(password);
			Thread.sleep(3000);
			driver.findElement(loginButton).click();
			Thread.sleep(3000);
			
		}
		

	
}
