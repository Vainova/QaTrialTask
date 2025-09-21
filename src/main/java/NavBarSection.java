import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavBarSection {
    public By elementLogin = By.xpath("//span[text()='Login']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NavBarSection(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void clickLoginPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(elementLogin));
        driver.findElement(elementLogin).click();
    }
}
