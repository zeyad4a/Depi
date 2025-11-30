package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // ------------------------------------
    // LOCATORS
    // ------------------------------------
    By myAccountMenu = By.cssSelector("span.d-none.d-lg-inline");
    By loginLink = By.linkText("Login");

    By emailField = By.cssSelector("input[type='email']");
    By passwordField = By.cssSelector("input[type='password']");
    By loginButton = By.cssSelector("button[type='submit']");

    By homeLogo = By.cssSelector("img[title='Your Store']");
    By opencartLogo = By.cssSelector("img[src*='opencart-logo.png']");
    By featuredProductsHeader = By.cssSelector("h3");

    By currencyDropdown = By.xpath("//span[@class=\"d-none d-md-inline\"]");
    By euroCurrency = By.xpath("//a[@href=\"EUR\"]");
    By updatedPrice = By.cssSelector("span.price-new");


    // ------------------------------------
    // METHODS
    // ------------------------------------

    public void openMyAccountMenu() {
        driver.findElement(myAccountMenu).click();
    }

    public void clickLogin() {
        driver.findElement(loginLink).click();
    }

    public void loginToStore(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public boolean isHomeLogoDisplayed() {
        return driver.findElement(homeLogo).isDisplayed();
    }

    public boolean isOpenCartLogoDisplayed() {
        return driver.findElement(opencartLogo).isDisplayed();
    }

    public boolean isFeaturedProductsVisible() {
        return driver.findElement(featuredProductsHeader).isDisplayed();
    }

    public void openCurrencyDropdown() {
        driver.findElement(currencyDropdown).click();
    }

    public void selectEuroCurrency() {
        driver.findElement(euroCurrency).click();
    }

    public boolean isPriceUpdated() {
        return driver.findElement(updatedPrice).isDisplayed();
    }
}
