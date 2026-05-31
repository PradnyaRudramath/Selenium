package WebElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class InternetLoginTest {

    static void main(String[] args) throws InterruptedException {


        /* Locators:
        1. Id
        2. Name
        3. TagName
        4. ClassName
        5. LinkText
        6. Partial LinkText
        7. Xpath
        8. CSS Selector

         */


        WebDriver driver = new EdgeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        String PageText=driver.findElement(By.tagName("h2")).getText();
        System.out.println("Page title is: " + PageText);

        WebElement userNameField=driver.findElement(By.id("username"));
        userNameField.sendKeys("tomsmith");
        Thread.sleep(5000);

        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        Thread.sleep(5000);

        driver.findElement(By.tagName("button")).click();
        Thread.sleep(5000);

        driver.quit();
    }

}
