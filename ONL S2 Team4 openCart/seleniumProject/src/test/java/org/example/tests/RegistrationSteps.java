package org.example.tests;

import io.cucumber.java.en.*;
import org.example.RegistrationPage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import support.DriverManager;

import static org.testng.Assert.*;
import java.time.Duration;

public class RegistrationSteps {

    private final DriverManager dm;
    RegistrationPage reg;

    public RegistrationSteps(DriverManager dm) {
        this.dm = dm; // نفس الفكرة في كل Step class
    }

    @Given("user is on the registration page")
    public void user_is_on_registration_page() {
        dm.driver.get("http://localhost/demo/index.php?route=account/register");
        reg = new RegistrationPage(dm.driver);
    }

    @When("user enters firstname {string}, lastname {string}")
    public void user_enters_name(String first, String last) {
        reg.enterFirstName(first);
        reg.enterLastName(last);
    }

    @When("user enters email {string}")
    public void user_enters_email(String email) {
        reg.enterEmail(email);
    }

    @When("user enters password {string}")
    public void user_enters_password(String pass) {
        reg.enterPassword(pass);
    }

    @When("user accepts the privacy policy")
    public void user_accepts_privacy_policy() {
        reg.acceptPrivacyPolicy();
    }

    @When("user clicks on continue button")
    public void user_clicks_on_continue_button() {
        reg.clickContinue();
    }

    @Then("a message {string} should appear")
    public void success_message_should_appear(String expected) {
        assertTrue(reg.getConfirmationMessage().contains(expected));
    }

    @Then("error {string} should appear")
    public void error_should_appear(String expected) {

        WebDriverWait wait = new WebDriverWait(dm.driver, Duration.ofSeconds(10));
        WebElement alert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".alert.alert-danger.alert-dismissible")
                )
        );

        assertTrue(alert.getText().contains(expected));
    }

}
