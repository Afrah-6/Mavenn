package Example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Tab {
	public static void main(String args[]) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		String initial=driver.getWindowHandle();
		
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://workspace.google.com/intl/en-US/gmail/");
		//Ensure there are two windows open
		System.out.println(driver.getWindowHandles().size());
		//Switch back to original window
		driver.switchTo().window(initial);
		Thread.sleep(800);
		
		//Closes the main window and verify only one window is left
		driver.close();
		System.out.println(driver.getWindowHandles().size());
		
		
		
		
		driver.quit();
		
	}

}
