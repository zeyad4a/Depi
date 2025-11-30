package org.example.tests;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.Checkout;
import org.example.LoginPage;
import org.example.ProductPage;
import org.example.tests.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class CheckoutSteps {

    WebDriver driver = Hooks.getDriver();
    LoginPage loginPage;
    ProductPage productPage;
    Checkout checkoutPage;

    @Given("I open the login page")
    public void i_open_the_login_page() {
        driver.get("http://localhost/demo/index.php?route=account/login&language=en-gb");
    }

    @Given("I login with email {string} and password {string}")
    public void i_login_with_email_and_password(String email, String password) {
        loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        // you may add an explicit wait here if needed
    }

    @Given("I add product {string} to the cart")
    public void i_add_product_to_the_cart(String productName) throws InterruptedException {
        productPage = new ProductPage(driver);
        // if your ProductPage has a method to search / open product, call it:
        // productPage.get_product_details(productName);
        // productPage.addItemToCart();
        // If you used clicking by image as in the test, fallback:
        Thread.sleep(1000);
        // try to find product by name and click (best practice: implement this in ProductPage)
        // fallback simple click (matches your previous test)
        driver.findElement(By.className("img-fluid")).click();
        Thread.sleep(1000);
        productPage.addItemToCart();
    }

    @Given("I open the checkout page")
    public void i_open_the_checkout_page() {
        checkoutPage = new Checkout(driver);
        // if your site requires clicking 'Checkout' navigation, do it here.
        // Otherwise assume productPage.addItemToCart() put us on cart/checkout flow.
    }

    @When("I fill billing details with:")
    public void i_fill_billing_details_with(DataTable table) {
        List<Map<String,String>> rows = table.asMaps(String.class, String.class);
        Map<String,String> data = rows.get(0);

        String first = data.getOrDefault("first", "");
        String last = data.getOrDefault("last", "");
        String address1 = data.getOrDefault("address1", "");
        String address2 = data.getOrDefault("address2", "");
        String city = data.getOrDefault("city", "");
        String postcode = data.getOrDefault("postcode", "");
        String company = data.getOrDefault("company", "");

        checkoutPage.fillBillingDetails(first, last, address1, address2, city, postcode, company);
    }

    @When("I continue shipping")
    public void i_continue_shipping() {
        checkoutPage.continueShipping();
    }

    @When("I continue payment")
    public void i_continue_payment() {
        checkoutPage.continuePayment();
    }

    @When("I confirm the order")
    public void i_confirm_the_order() {
        checkoutPage.confirmOrder();
    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String expected) {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains(expected), "Expected title to contain: " + expected + " but was: " + title);
    }

    @Then("I should see an error message that contains {string}")
    public void i_should_see_an_error_message_that_contains(String expected) {
        String err = checkoutPage.getErrorMessage();
        Assert.assertTrue(err.toLowerCase().contains(expected.toLowerCase()), "Expected error to contain: " + expected + " but was: " + err);
    }
}

