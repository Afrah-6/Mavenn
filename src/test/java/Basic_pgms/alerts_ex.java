package Basic_pgms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alerts_ex {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com/test/delete_customer.php");

        driver.findElement(By.name("Customer ID")).sendKeys("53920");
        driver.findElement(By.name("Submit")).submit();

        Alert alert = driver.switchTo().alert();
        String alertMessage = driver.switchTo().alert().getText();

        System.out.println(alertMessage);
        alert.accept();
    }
}
