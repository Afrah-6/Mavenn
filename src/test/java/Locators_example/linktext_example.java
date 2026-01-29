package Locators_example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class linktext_example {
	  public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("http://www.google.com");
	        Thread.sleep(3000);

	        driver.findElement(By.linkText("Gmail")).click();
	        driver.navigate().back();
	        Thread.sleep(3000);

	        driver.findElement(By.linkText("Images")).click();
	        Thread.sleep(3000);

	        driver.quit();
	    }


}
