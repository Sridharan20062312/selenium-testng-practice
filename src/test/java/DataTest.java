import org.testng.Assert;
import org.testng.annotations.*;

public class DataTest extends LoginTest {

    @DataProvider(name = "wrongLogins")
    public Object[][] data() {
        return new Object[][] {
            {"tomsmith", "abc", "Your password is invalid!"},
            {"kumar", "SuperSecretPassword!", "Your username is invalid!"}
        };
    }

    @Test(dataProvider = "wrongLogins")
    public void wrongLogin(String user, String pass, String expected) {
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(org.openqa.selenium.By.id("username")).sendKeys(user);
        driver.findElement(org.openqa.selenium.By.id("password")).sendKeys(pass);
        driver.findElement(org.openqa.selenium.By.cssSelector("button[type='submit']")).click();
        String message = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
            .until(d -> d.findElement(org.openqa.selenium.By.id("flash"))).getText();
        Assert.assertTrue(message.contains(expected));
    }
}
