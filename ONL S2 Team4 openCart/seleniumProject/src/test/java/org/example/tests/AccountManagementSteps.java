package org.example.tests;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.example.AccountManagementPage;
import org.example.tests.Hooks;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class AccountManagementSteps {

    WebDriver driver = Hooks.getDriver();
    AccountManagementPage accountPage;

    @Given("I am logged in with email {string} and password {string}")
    public void i_am_logged_in_with_email_and_password(String email, String password) {
        driver.get("http://localhost/demo/index.php?route=account/login");
        accountPage = new AccountManagementPage(driver);
        accountPage.login(email, password);
    }

    @When("I open the Edit Account page")
    public void i_open_the_edit_account_page() {
        accountPage.openEditAccountPage();
    }

    @When("I update account information with:")
    public void i_update_account_information_with(DataTable table) {
        List<Map<String, String>> rows = table.asMaps(String.class, String.class);
        Map<String, String> data = rows.get(0);
        accountPage.updateAccount(
                data.get("firstName"),
                data.get("lastName"),
                data.get("email")
        );
    }

    @Then("I should see a success message containing {string}")
    public void i_should_see_a_success_message_containing(String expectedText) {
        String msg = accountPage.getSuccessMessage();
        Assert.assertTrue(msg.toLowerCase().contains(expectedText.toLowerCase()),
                "Expected success message to contain: " + expectedText + " but was: " + msg);
    }

    @Then("I should see a validation error")
    public void i_should_see_a_validation_error() {
        Assert.assertTrue(accountPage.validationErrorDisplayed(), "Expected validation error, but none found.");
    }

    @When("I open the Change Password page")
    public void i_open_the_change_password_page() {
        accountPage.openPasswordPage();
    }

    @When("I change my password from {string} to {string}")
    public void i_change_my_password_from_to(String currentPassword, String newPassword) {
        accountPage.changePassword(currentPassword, newPassword);
    }

    @Then("I should see a password mismatch error")
    public void i_should_see_a_password_mismatch_error() {
        Assert.assertTrue(accountPage.mismatchErrorVisible(), "Expected password mismatch error, but none found.");
    }
}

