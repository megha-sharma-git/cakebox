package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GoogleHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void acceptCookies() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("L2AGLb"))).click();
    }

    public void search(String query) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("APjFqb"))).sendKeys(query);
    }

    public void submitSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(By.name("btnK"))).click();
    }

    public void submitSearchWithEnter() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("APjFqb"))).sendKeys(Keys.ENTER);
    }
}
