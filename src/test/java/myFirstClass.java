import com.sun.jna.WString;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class myFirstClass {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com");
//        String googleSource= driver.getPageSource();
//        System.out.println("Google page source: "+ googleSource);

        String googleHandle= driver.getWindowHandle();
        System.out.println("Handle: "+googleHandle);
        String googleTitle = driver.getTitle();
        System.out.println("Google title is : " +googleTitle);

        driver.navigate().to("https://github.com/Ashraful0010");
        String gitHubUrl = driver.getCurrentUrl();
        System.out.println("Github url : "+ gitHubUrl);

        driver.navigate().back();
        String googleUrl = driver.getCurrentUrl();
        System.out.println("Google url is : "+ googleUrl);

        driver.navigate().refresh();
        googleUrl = driver.getCurrentUrl();
        System.out.println("Google url is : "+ googleUrl);

        //Thread.sleep(3000);
        driver.navigate().forward();
        gitHubUrl = driver.getCurrentUrl();
        System.out.println("Github url : "+ gitHubUrl);
        String gitHubTitle = driver.getTitle();
        System.out.println("Github title is : " + gitHubTitle);
        //Thread.sleep(3000);
        driver.quit();
    }
}
