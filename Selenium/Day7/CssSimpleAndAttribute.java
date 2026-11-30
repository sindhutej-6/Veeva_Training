import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class CssSimpleAndAttribute {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        WebElement simpleId = driver.findElement(By.cssSelector("#user-name"));
        simpleId.sendKeys("standard_user");

        WebElement simpleClass = driver.findElement(By.cssSelector(".form_input"));
        
        WebElement simpleTag = driver.findElement(By.cssSelector("form"));

        WebElement attrExact = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        
        WebElement attrStartsWith = driver.findElement(By.cssSelector("input[id^='pass']"));
        attrStartsWith.sendKeys("secret_sauce");

        WebElement attrEndsWith = driver.findElement(By.cssSelector("input[id$='word']"));
        
        WebElement attrContains = driver.findElement(By.cssSelector("input[placeholder*='ser']"));

        WebElement loginBtn = driver.findElement(By.cssSelector(".btn_action"));
        loginBtn.click();

        Thread.sleep(2000);
        driver.quit();
    }
}
