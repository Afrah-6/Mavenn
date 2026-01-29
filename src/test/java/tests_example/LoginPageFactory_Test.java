package tests_example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages_ex.LoginPageFactory;

public class LoginPageFactory_Test {

	
public static void main(String args[]) throws InterruptedException {
	WebDriver driver;
	LoginPageFactory logintest;
	
	driver=new ChromeDriver();
	logintest=new LoginPageFactory(driver);
	
	logintest.navigateTo();
	logintest.login("standard_user","secret_sauce");
	
	Thread.sleep(900);
	logintest.navigateTo();
	logintest.login("wrong_user","wrong_password");


	
	driver.quit();

}
}
