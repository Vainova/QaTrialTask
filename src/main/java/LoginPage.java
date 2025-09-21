import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    public By loginButton = By.xpath("//button[@id='login']");
    public By logOutButton = By.xpath("//button[@id='submit']");

    public By userNameField = By.id("userName");
    public By passwordField = By.id("password");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillInNameField(String userName) {
        driver.findElement(userNameField).sendKeys(userName);
    }

    public void fillInPasswordField(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickButtonLogin() {
        driver.findElement(loginButton).click();
    }
}
