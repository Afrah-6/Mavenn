package Locators_example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absolute_xpath_ex {
	   public static void main(String[] args) throws InterruptedException {

		  WebDriver driver=new ChromeDriver();
		  driver.manage().window().maximize();

	        driver.get("http://www.google.com");
	        Thread.sleep(3000);

	        driver.findElement(
	       By.xpath("/html/body/div[2]/div[2]/div/div/header/div[1]/div[2]/a")).click();

	        Thread.sleep(3000);
	        driver.quit();
	    }


}
