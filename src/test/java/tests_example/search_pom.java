package tests_example;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import Pages_ex.search_ex;

public class search_pom {
	static WebDriver driver;
	public static void main(String args[]) throws InterruptedException
	{
		search_ex();
		driver.quit();
	}
	
	public static void search_ex() throws InterruptedException {
		driver =new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
        search_ex.textbox_search(driver).sendKeys("India");
        Thread.sleep(3000);
		search_ex.textbox_search(driver).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
	}
	

}
