package org.example.tests;

import io.cucumber.java.en.*;
import org.example.LoginPage;
import org.example.ShoppingCart;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import support.DriverManager;

import static org.testng.Assert.*;

import java.time.Duration;

public class ShoppingCartSteps {

    private final DriverManager dm;
    private ShoppingCart cart;

    public ShoppingCartSteps(DriverManager dm) {
        this.dm = dm;
    }

    @Given("user is logged in")
    public void user_is_logged_in() {
        dm.driver.get("http://localhost/demo/index.php?route=account/login&language=en-gb");
        LoginPage login = new LoginPage(dm.driver);
        login.login("sara@test00000.com", "Test@000000");
    }

    @Given("user is on the home page")
    public void user_is_on_home_page() {
        dm.driver.navigate().to("http://localhost/demo/");
        cart = new ShoppingCart(dm.driver);
    }

    @When("user navigates to the cart page")
    public void user_navigates_to_cart_page() {
        cart.navigate_to_cart();
    }

    @Then("cart message should be {string}")
    public void cart_message_should_be(String expectedMessage) {
        String actual = cart.get_message();
        assertTrue(actual.contains(expectedMessage));
    }

    @When("user adds product {string} to cart")
    public void user_adds_product_to_cart(String product) {
        cart.addToCart(product);

        WebDriverWait wait = new WebDriverWait(dm.driver, Duration.ofSeconds(10));
        WebElement alert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='alert alert-success alert-dismissible']")
                )
        );

        assertTrue(alert.getText().contains("Success: You have added " + product));
        wait.until(ExpectedConditions.invisibilityOf(alert));
    }

    @Then("cart should contain product {string}")
    public void cart_should_contain_product(String product) {
        String item = cart.getCartItem();
        assertTrue(item.contains(product));
    }

    @When("user removes item from cart")
    public void user_removes_item_from_cart() {
        cart.removeItem2();
    }
}
