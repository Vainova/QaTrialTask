import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class BooksPage {
    private final By booksElement = By.xpath("//div[@class='rt-tbody']/div[@class='rt-tr-group' and .//a[not(text()='')]]");
    private final By titleElement = By.xpath(".//span[@class='mr-2']/a");
    private final By authorElement = By.xpath(".//div[contains(@class, 'rt-td')][3]");
    private final By publisherElement = By.xpath(".//div[contains(@class, 'rt-td')][4]");
    private final By loginButton = By.xpath("//button[@id='login']");

    public WebDriver driver;
    public WebDriverWait wait;

    public BooksPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        driver.findElement(loginButton).click();
    }

    // метод для скролла сгенерирован AI
    public void scrollToButton() throws Exception {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(1000);
    }

    private List<Books> getAllBooks() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(booksElement));
        List<WebElement> bookRows = driver.findElements(booksElement);
        List<Books> books = new ArrayList<>();

        for (WebElement row : bookRows) {
            try {
                Books book = extractBooksFromRow(row);
                books.add(book);
            } catch (Exception e) {
                log.error("Не удалось извлечь книгу: " + e.getMessage());
            }
        }
        return books;
    }

    public List<String> getBooksTitles() {
        List<Books> books = getAllBooks();
        List<String> titles = new ArrayList<>();

        for (Books book : books) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    private Books extractBooksFromRow(WebElement row) {
        String title = row.findElement(titleElement).getText();
        String author = row.findElement(authorElement).getText();
        String publisher = row.findElement(publisherElement).getText();

        return Books.builder()
                .title(title)
                .author(author)
                .publisher(publisher)
                .build();
    }
}
