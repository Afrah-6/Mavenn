package Locators_example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class relative_xpath_ex {
	  public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("http://www.google.com");
	        Thread.sleep(3000);

	        driver.findElement(By.xpath("//a[@class='gb_Z']")).click();

	        driver.quit();
	    }


}
