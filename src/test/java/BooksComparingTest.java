import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Log4j2
public class BooksComparingTest {
    static WebDriver driver;
    static BooksPage booksPage;
    static BooksAPI booksAPI;

    @BeforeEach
    public void setUp() {
        log.info("SetUp Start");
        WebDriverManager.chromedriver().setup();
        DriverObject driverObject = new DriverObject();

        driver = driverObject.initDriver();
        booksPage = new BooksPage(driver);
        booksAPI = new BooksAPI();
        log.info("SetUp Successful");
    }

    @Test
    @DisplayName("Проверка соответствия книг на сайте и с апишки")
    public void testComparingBooksTitles() {

        List<String> titlesFromSite = booksPage.getBooksTitles();
        log.info("Книги с сайта" + titlesFromSite);

        List<String> titlesFromAPI = booksAPI.getBooksTitles();
        log.info("Книги с апишки" + titlesFromAPI);

        assertEquals(titlesFromSite.size(), titlesFromAPI.size());
        assertTrue(titlesFromSite.containsAll(titlesFromAPI));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
