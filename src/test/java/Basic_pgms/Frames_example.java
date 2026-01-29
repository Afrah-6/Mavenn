package Basic_pgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_example {
	   public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://the-internet.herokuapp.com/frames");

	        driver.findElement(By.linkText("Nested Frames")).click();

	        // Switch to bottom frame
	        driver.switchTo().frame("frame-bottom");
	        WebElement l = driver.findElement(By.cssSelector("body"));
	        System.out.println("Bottom frame text: " + l.getText());

	        // Switch back to parent frame
	        driver.switchTo().parentFrame();

	        // Switch to top frame
	        driver.switchTo().frame("frame-top");

	        // Switch to middle frame using index
	        driver.switchTo().frame(1);
	        WebElement sec = driver.findElement(By.id("content"));
	        System.out.println(sec.getText());

	        // Count frames at different levels
	        System.out.println(driver.findElements(By.tagName("frame")).size());

	        driver.switchTo().parentFrame();
	        System.out.println(driver.findElements(By.tagName("frame")).size());

	        driver.switchTo().parentFrame();
	        System.out.println(driver.findElements(By.tagName("frame")).size());

	        driver.switchTo().parentFrame();

	        driver.quit();
	   }

}
