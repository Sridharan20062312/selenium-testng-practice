import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

public class FirstTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void checkTitle() {
        driver.get("https://www.selenium.dev");
        Assert.assertTrue(driver.getTitle().contains("Selenium"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
