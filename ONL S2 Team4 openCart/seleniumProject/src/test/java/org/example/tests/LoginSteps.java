package org.example.tests;

import io.cucumber.java.en.*;
import org.example.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.DriverManager;

import static org.testng.Assert.*;

import java.time.Duration;

    public class LoginSteps {

        private final DriverManager dm;
        LoginPage login;

        public LoginSteps(DriverManager dm) {
            this.dm = dm;
        }

        @Given("the user opens the login page")
        public void openLoginPage() {
            dm.driver.get("http://localhost/demo/index.php?route=account/login&language=en-gb");
            login = new LoginPage(dm.driver);
        }

        @When("the user enters email {string}")
        public void enterEmail(String email) {
            login.enter_email(email);
        }

        @When("the user enters password {string}")
        public void enterPassword(String pass) {
            login.enter_pass(pass);
        }

        @When("the user clicks the login button")
        public void clickLoginButton() {
            login.click_login_button();
        }

        @Then("the user should be redirected to {string}")
        public void verifySuccessfulLogin(String expectedText) {
            assertEquals(login.getMessage(), expectedText);
        }

        @Then("an error message should appear saying {string}")
        public void verifyErrorMessage(String expectedMessage) {

            WebDriverWait wait = new WebDriverWait(dm.driver, Duration.ofSeconds(10));
            WebElement alert = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".alert.alert-danger.alert-dismissible")
                    )
            );

            assertTrue(alert.getText().contains(expectedMessage));
        }
    }

