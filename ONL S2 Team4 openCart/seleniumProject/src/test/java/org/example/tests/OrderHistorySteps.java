package org.example.tests;

import io.cucumber.java.en.*;
import org.example.LoginPage;
import org.example.OrderHistoryPage;
import org.example.tests.Hooks;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class OrderHistorySteps {

    WebDriver driver = Hooks.getDriver();
    OrderHistoryPage orderHistoryPage;
    LoginPage loginPage;

    @Given("I am logged in with email {string} and password {string}")
    public void i_am_logged_in_with_email_and_password(String email, String password) {
        driver.get("http://localhost/demo/index.php?route=account/login&language=en-gb");
        loginPage = new LoginPage(driver);
        loginPage.login(email, password);
    }

    @Given("I navigate to Order History page")
    public void i_navigate_to_order_history_page() {
        orderHistoryPage = new OrderHistoryPage(driver);
        orderHistoryPage.openOrderHistory();
    }

    @When("I view my order history")
    public void i_view_my_order_history() {
        // Already on the page (no extra action)
    }

    @Then("I should see a message {string}")
    public void i_should_see_a_message(String expectedMessage) {
        String actual = orderHistoryPage.getNoOrdersMessage();
        Assert.assertEquals(actual, expectedMessage);
    }

    @When("I view the first order")
    public void i_view_the_first_order() {
        orderHistoryPage = new OrderHistoryPage(driver);
        orderHistoryPage.openFirstOrder();
    }

    @Then("the shipping address should be visible")
    public void the_shipping_address_should_be_visible() {
        Assert.assertTrue(orderHistoryPage.isShippingAddressVisible());
    }

    @Then("the products section should be visible")
    public void the_products_section_should_be_visible() {
        Assert.assertTrue(orderHistoryPage.isProductsSectionVisible());
    }

    @Then("the totals section should be visible")
    public void the_totals_section_should_be_visible() {
        Assert.assertTrue(orderHistoryPage.isTotalsSectionVisible());
    }

    @Then("the order status should be visible")
    public void the_order_status_should_be_visible() {
        Assert.assertTrue(orderHistoryPage.isOrderStatusVisible());
    }
}

