package org.example.tests;

import io.cucumber.java.en.*;
import org.example.LoginPage;
import org.example.ProductDetails;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.DriverManager;

import static org.testng.Assert.*;

import java.time.Duration;

public class ProductDetailsSteps {

    private final DriverManager dm;
    ProductDetails pro;

    public ProductDetailsSteps(DriverManager dm) {
        this.dm = dm;
    }

    @Given("user is logged in")
    public void user_is_logged_in() {
        dm.driver.get("http://localhost/demo/index.php?route=account/login&language=en-gb");

        LoginPage login = new LoginPage(dm.driver);
        login.login("sara@test0000000000000.com", "Test@00000000");
    }

    @Given("user is on the home page")
    public void user_is_on_home_page() {
        dm.driver.navigate().to("http://localhost/demo/");
        pro = new ProductDetails(dm.driver);
    }

    @When("user opens product details for {string}")
    public void user_opens_product_details_for(String name) {
        pro.get_product_details(name);
    }

    @Then("product title should be {string}")
    public void product_title_should_be(String expected) {
        String actual = pro.getProductName();
        assertEquals(actual, expected);
    }

    @When("user clicks compare button for {string}")
    public void user_clicks_compare_button_for(String name) {
        pro.compare(name);
    }

    @When("user clicks wishlist button for {string}")
    public void user_clicks_wishlist_button_for(String name) {
        pro.wishList(name);
    }

    @Then("success message {string} should appear")
    public void success_message_should_appear(String expectedMsg) {

        WebDriverWait wait = new WebDriverWait(dm.driver, Duration.ofSeconds(10));
        WebElement alert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='alert alert-success alert-dismissible']")
                )
        );

        assertTrue(alert.getText().contains(expectedMsg));
        wait.until(ExpectedConditions.invisibilityOf(alert));
    }
}
