import org.testng.annotations.Test;

public class PriorityTest {

    @Test(priority = 1, groups = "smoke")
    public void openApp() {
        System.out.println("1. Open app");
    }

    @Test(priority = 2, groups = "smoke")
    public void login() {
        System.out.println("2. Login");
    }

    @Test(priority = 3)
    public void logout() {
        System.out.println("3. Logout");
    }
}
