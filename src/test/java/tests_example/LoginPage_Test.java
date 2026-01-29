package tests_example;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import Pages_ex.LoginPage;

public class LoginPage_Test {
	
public static void main(String args[]) throws InterruptedException {
	WebDriver driver;
	LoginPage loginpage;
	
	driver=new ChromeDriver();
	loginpage=new LoginPage(driver);
	
	loginpage.navigateTo();
	loginpage.login("standard_user","secret_sauce");
	
	Thread.sleep(900);
	loginpage.navigateTo();
	loginpage.login("wrong_user","wrong_password");

	System.out.println(loginpage.getErrorMessage());
	
	driver.quit();

	
}


}
