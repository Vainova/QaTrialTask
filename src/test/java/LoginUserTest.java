import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class LoginUserTest {
    static WebDriver driver;
    static BooksPage booksPage;
    static NavBarSection navBarSection;
    static LoginPage loginPage;

    String userName = "vafel";
    String password = "Astring123!";

    @BeforeEach
    void setUp() {
        log.info("SetUp Start");
        WebDriverManager.chromedriver().setup();
        DriverObject driverObject = new DriverObject();
        driver = driverObject.initDriver();

        booksPage = new BooksPage(driver);
        navBarSection = new NavBarSection(driver);
        loginPage = new LoginPage(driver);
        log.info("SetUp Successful");
    }

    @Test
    @DisplayName("Successful Login By navbar")
    public void successfulLoginByNavbar() throws Exception {
        booksPage.scrollToButton();
        navBarSection.clickLoginPage();
        log.info("Login pages opened");

        loginPage.fillInNameField(userName);
        loginPage.fillInPasswordField(password);
        log.info("filled field");
        loginPage.clickButtonLogin();

        Assertions.assertTrue(driver.findElement(loginPage.logOutButton).isDisplayed());
    }

    @Test
    @DisplayName("Successful Login")
    public void successfulLogin() {
        booksPage.clickLogin();
        log.info("Login pages opened");

        loginPage.fillInNameField(userName);
        loginPage.fillInPasswordField(password);
        log.info("filled field");
        loginPage.clickButtonLogin();

        Assertions.assertTrue(driver.findElement(loginPage.logOutButton).isDisplayed());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
