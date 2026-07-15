package Invoice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TransectionalInvoice {

    public static void main(String[] args) {

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Open website
        driver.get("https://exchange.zamplia.com/");

        // Print page title
        System.out.println(driver.getTitle());

        // Close browser
        // driver.quit();
    }
}