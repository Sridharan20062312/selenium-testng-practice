import java.io.IOException;
import java.nio.file.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.testng.*;
import org.testng.annotations.*;

public class ScreenshotTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void failingTest() {
        driver.get("https://the-internet.herokuapp.com/login");
        Assert.assertTrue(driver.getTitle().contains("Internet"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(Path.of("screenshots"));
            Files.write(Path.of("screenshots", result.getName() + ".png"), image);
        }
        driver.quit();
    }
}
