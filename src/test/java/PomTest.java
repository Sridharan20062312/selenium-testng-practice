import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class PomTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void loginWithPom() {
        LoginPage page = new LoginPage(driver);
        page.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(page.getMessage().contains("secure area"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
