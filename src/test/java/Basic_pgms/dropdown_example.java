package Basic_pgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown_example {
	   public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.navigate().to("https://demo.guru99.com/test/newtours/register.php");

	        Thread.sleep(3000);

	        WebElement obj = driver.findElement(By.name("country"));

	        Select sel = new Select(obj);
	        sel.selectByVisibleText("INDIA");

	        Thread.sleep(3000);

	        boolean bDisplayed = obj.isDisplayed();
	        boolean bEnabled = obj.isEnabled();

	        // Thread.sleep(3000):
	        // sel.selectByVisibleText("INDIA");
	        sel.selectByIndex(2);

	        System.out.println("Dropdown display: " + bDisplayed);
	        System.out.println("Dropdown display: " + bEnabled);

	        driver.quit();
	    }




}
