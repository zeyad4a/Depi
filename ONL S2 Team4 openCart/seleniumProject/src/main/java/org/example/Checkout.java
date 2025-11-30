package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Checkout {

    WebDriver driver;

    // ---------------- Locators (REAL Checkout Page OpenCart 2) ----------------

    // Guest Checkout Button
    private By guestButton = By.id("button-account");

    // Billing Details

    private By firstNameField = By.xpath("//input[@name=\"firstname\"]");
    private By lastNameField    = By.name("lastname");
    private By companyField   = By.name("company");
    private By address1Field     = By.name("address_1");
    private By address2Field     = By.name("address_2");
    private By postCodeField    = By.name("postcode");
    private By cityField    = By.name("city");
    private By countryDropdown  = By.name("country_id");
    private By countryDropdownChoise  = By.xpath("//option[@value=\"222\"]");
    private By RegionDropdown     = By.name("zone_id");
    private By RegionDropdownChoise    = By.xpath("//option[@value=\"3513\"]");
    private By continueBillingButton = By.xpath("//button[@class=\"btn btn-primary\"]");

    // Shipping Method
    private By shippingMethodContinueButton = By.id("button-shipping-methods");// ID is unique
    private By getShippingMethodContinueButton2 = By.id("button-shipping-method");

    // Payment Method
    private By paymentMethodContinueButton = By.id("button-payment-methods");
    private By paymentMethodContinueButton2 = By.id("button-payment-method");

    // Confirm Order
    private By confirmOrderButton = By.id("button-confirm");

    // Error message
    private By errorMessage = By.xpath("//div[@class=\"invalid-feedback d-block\"]");


    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    // ---------------- Actions ----------------

    public void clickContinueAsGuest() {
        driver.findElement(guestButton).click();
    }

    public void fillBillingDetails(String first, String last, String address1 ,String address2, String city,
                                   String postcode , String company) {

        driver.findElement(firstNameField).sendKeys(first);
        driver.findElement(lastNameField).sendKeys(last);
        driver.findElement(address1Field).sendKeys(address1);
        driver.findElement(address2Field).sendKeys(address2);
        driver.findElement(companyField).sendKeys(company);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(postCodeField).sendKeys(postcode);
        driver.findElement(countryDropdown).click();
        driver.findElement(countryDropdownChoise).click();
        driver.findElement(RegionDropdown).click();
        driver.findElement(RegionDropdownChoise).click();
        driver.findElement(countryDropdownChoise).click();

        driver.findElement(continueBillingButton).click();
    }

    public void continueShipping() {
        driver.findElement(shippingMethodContinueButton).click();
        driver.findElement(getShippingMethodContinueButton2).click();
    }

    public void continuePayment() {
        driver.findElement(paymentMethodContinueButton).click();
        driver.findElement(paymentMethodContinueButton2).click();
    }

    public void confirmOrder() {
        driver.findElement(confirmOrderButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
