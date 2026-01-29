package Locators_example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class name_locatorex {
	  public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("http://www.saucedemo.com");
	        Thread.sleep(3000);

	        WebElement name = driver.findElement(By.name("user-name"));
	        name.sendKeys("standard_user");

	        WebElement pwd = driver.findElement(By.name("password"));
	        pwd.sendKeys("secret-sauce");

	        Thread.sleep(3000);

	        WebElement lgn = driver.findElement(By.name("login-button"));
	        lgn.click();

	        Thread.sleep(3000);
	        driver.quit();
	  }

}
