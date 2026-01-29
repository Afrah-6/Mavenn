package Pages_ex;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {
	private WebDriver driver;
	private final String url="https://www.saucedemo.com/";
	
	
	@FindBy(id="user-name")
	private WebElement usernameField;
	
	
	@FindBy(id="password")
	private WebElement passwordField;
	
	@FindBy(id="login-button")
	private WebElement loginButton;
	
	@FindBy(css="h3[data-test='error']")
	private WebElement errorMessage;

	
	//Constructor
	public LoginPageFactory(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
}
	
	//Navigate to LogIn Page
	public void navigateTo() {
			driver.get(url);
		
	}
	
	//Perform Login Action
		public void login(String username, String password) throws InterruptedException {
		    usernameField.sendKeys(username);
			Thread.sleep(3000);
			passwordField.sendKeys(password);
			Thread.sleep(3000);
			loginButton.click();
			Thread.sleep(3000);
			
			
		}

		
		

	

}
