package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import pages.GoogleHomePage;
import pages.CakeboxHomePage;

public class StepToReproduce {
    public static WebDriver driver;
    private GoogleHomePage google;
    private CakeboxHomePage cakebox;

    @Given(": I am on google home page {string}")
    public void i_am_on_google_home_page(String url) {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get(url);
        google = new GoogleHomePage(driver);
    }

    @When("I am on google home page and able to accept cookies")
    public void i_am_on_google_home_page_and_able_to_accept_cookies() {
        google.acceptCookies();
    }

    @And("As a user i am able to search in text")
    public void as_a_user_i_am_able_to_search_in_text() {
        google.search("cake box victoria road");
    }

    @And("click on google search")
    public void click_on_google_search() {
        google.submitSearch();
    }

    @And("As a user i am navigated to the cake box website and able to accept cookies")
    public void as_a_user_i_am_navigated_to_the_cake_box_website_and_able_to_accept_cookies() {
        driver.navigate().to("https://www.cakebox.com/");
        cakebox = new CakeboxHomePage(driver);
        cakebox.acceptCookies();
    }

    @And("Click on cakes")
    public void click_on_cakes() {
        cakebox.clickCakes();
    }

    @And("Select birtday")
    public void select_birtday() {
        // TODO: implement selection flow using page object
    }

    @And("Select Hazelnut Speculoos Bliss")
    public void select_hazelnut_speculoos_bliss() {
        // TODO: implement selection flow using page object
    }

    @And("Select Size and serving")
    public void select_size_and_serving() {
        // TODO
    }

    @And("Select {int}\" serving")
    public void select_serving(Integer int1) {
        // TODO
    }

    @When("Click on add to basket")
    public void click_on_add_to_basket() {
        cakebox.addToBasket();
    }

    @When("Add  text address field as postcode and select from dropdown")
    public void add_text_address_field_as_postcode_and_select_from_dropdown() {
        cakebox.enterPostcodeAndSelect("SW1A 1AA");
    }

    @And("Click enter")
    public void click_enter() {
        // handled by page object where appropriate
    }

    @And("Click to Add to basket")
    public void click_to_add_to_basket() {
        cakebox.addToBasket();
    }

    @Then("item should be added in to the basket")
    public void item_should_be_added_in_to_the_basket() {
        assert cakebox.isItemInBasket();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
