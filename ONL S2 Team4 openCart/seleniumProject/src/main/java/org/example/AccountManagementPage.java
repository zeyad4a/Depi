package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountManagementPage {

    WebDriver driver;

    // ----------------------------
    // CONSTRUCTOR
    // ----------------------------
    public AccountManagementPage(WebDriver driver) {
        this.driver = driver;
    }

    // ----------------------------
    // LOCATORS
    // ----------------------------
    By emailField = By.cssSelector("input[type='email']");
    By passwordField = By.cssSelector("input[type='password']");
    By loginButton = By.cssSelector("button[type='submit']");

    By firstNameField = By.cssSelector("input[name='firstname']");
    By lastNameField = By.cssSelector("input[name='lastname']");
    By emailEditField = By.cssSelector("input[name='email']");
    By saveChangesButton = By.cssSelector("button.btn.btn-primary");

    By successMessage = By.id("alert");
    By errorMessage = By.id("alert");

    // Change password
    By passwordMenu = By.linkText("Password");
    By newPassword = By.id("input-password");
    By confirmPassword = By.id("input-confirm");
    By passwordMismatchError = By.id("error-confirm");

    // ----------------------------
    // REUSABLE METHODS
    // ----------------------------


    public void login(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public void openEditAccountPage() {
        driver.get("http://localhost/demo/index.php?route=account/edit&language=en-gb&customer_token=1888a27a0e391ac85a6f9c2a9e");
    }

    public void updateAccount(String fname, String lname, String email) {
        WebElement first = driver.findElement(firstNameField);
        WebElement last = driver.findElement(lastNameField);
        WebElement mail = driver.findElement(emailEditField);

        first.clear();
        first.sendKeys(fname);

        last.clear();
        last.sendKeys(lname);

        mail.clear();
        mail.sendKeys(email);

        driver.findElement(saveChangesButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }

    public boolean validationErrorDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }

    // ----------------------------
    // PASSWORD CHANGE
    // ----------------------------

    public void openPasswordPage() {
        driver.get("http://localhost/demo/index.php?route=account/password&language=en-gb&customer_token=1888a27a0e391ac85a6f9c2a9e");
    }

    public void changePassword(String pass, String confirmPass) {
        driver.findElement(newPassword).clear();
        driver.findElement(newPassword).sendKeys(pass);

        driver.findElement(confirmPassword).clear();
        driver.findElement(confirmPassword).sendKeys(confirmPass);

        driver.findElement(saveChangesButton).click();
    }

    public boolean mismatchErrorVisible() {
        return driver.findElement(passwordMismatchError).isDisplayed();
    }
}
