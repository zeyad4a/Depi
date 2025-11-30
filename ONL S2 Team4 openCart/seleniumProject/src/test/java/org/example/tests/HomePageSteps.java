package org.example.tests;

import io.cucumber.java.en.*;
import org.example.HomePage;
import org.example.tests.Hooks;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePageSteps {

    WebDriver driver = Hooks.getDriver();
    HomePage homePage;

    @Given("I am on the Home page")
    public void i_am_on_the_home_page() {
        driver.get("http://localhost/demo/");
        homePage = new HomePage(driver);
    }

    @Then("the home page logo should be visible")
    public void the_home_page_logo_should_be_visible() {
        Assert.assertTrue(homePage.isHomeLogoDisplayed(), "Home page logo not visible");
    }

    @Then("the OpenCart logo should be visible")
    public void the_open_cart_logo_should_be_visible() {
        Assert.assertTrue(homePage.isOpenCartLogoDisplayed(), "OpenCart logo not visible");
    }

    @Then("the featured products section should be visible")
    public void the_featured_products_section_should_be_visible() {
        Assert.assertTrue(homePage.isFeaturedProductsVisible(), "Featured products section not visible");
    }

    @When("I open the currency dropdown")
    public void i_open_the_currency_dropdown() {
        homePage.openCurrencyDropdown();
    }

    @When("I select Euro currency")
    public void i_select_euro_currency() {
        homePage.selectEuroCurrency();
    }

    @Then("the product prices should be updated")
    public void the_product_prices_should_be_updated() {
        Assert.assertTrue(homePage.isPriceUpdated(), "Currency prices not updated");
    }
}

