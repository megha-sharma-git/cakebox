package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CakeboxHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CakeboxHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void acceptCookies() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("CybotCookiebotDialogBodyButton"))).click();
    }

    public void clickCakes() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[2]/div/nav/ul/li[2]/a/span[2]"))).click();
    }

    public void clickProductByName(String name) {
        // best-effort locator — may need adjustment
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'" + name + "')]"))).click();
    }

    public void selectSizeAndServing(String sizeText) {
        // placeholder: implement selection based on site structure
    }

    public void addToBasket() {
        // placeholder: implement add to basket interaction
    }

    public void enterPostcodeAndSelect(String postcode) {
        // placeholder: implement postcode interaction
    }

    public boolean isItemInBasket() {
        // placeholder: best-effort check
        try {
            return driver.findElements(By.cssSelector(".mini-basket, .basket, .cart")).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
