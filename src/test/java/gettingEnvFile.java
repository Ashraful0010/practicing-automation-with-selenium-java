import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class gettingEnvFile {
    static void main(String[] args) throws InterruptedException {
//        System.out.println(System.getenv("userId"));
//        System.out.println(System.getenv("pass"));

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys(System.getenv("userName"));
        driver.findElement(By.id("password")).sendKeys(System.getenv("pass"));
        driver.findElement(By.className("radius")).click();
        Thread.sleep(2000);

        driver.quit();
    }
}
