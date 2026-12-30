import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;
    By username = By.id("username");
    By password = By.id("password");
    By button = By.cssSelector("button[type='submit']");
    By flash = By.id("flash");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(button).click();
    }

    public String getMessage() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(d -> d.findElement(flash)).getText();
    }
}
