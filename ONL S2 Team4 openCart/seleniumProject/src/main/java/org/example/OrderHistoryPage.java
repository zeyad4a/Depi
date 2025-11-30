package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderHistoryPage {

    WebDriver driver;

    public OrderHistoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // --------------------------------------------------------
    // LOCATORS
    // --------------------------------------------------------

    By orderHistoryButton = By.linkText("View your order history");

    By noOrdersMessage = By.xpath("//p[contains(text(),'You have not made any previous orders!')]");

    // Replace these when you know the correct locators:
    By viewOrderButton = By.cssSelector("a.btn-info");          // Example
    By shippingAddress = By.cssSelector("#content .col-sm-4");  // Example
    By productsSection = By.cssSelector("#content table");      // Example
    By totalsSection = By.cssSelector("#content .table-bordered"); // Example
    By orderStatus = By.cssSelector("#content td.text-left");   // Example


    // --------------------------------------------------------
    // METHODS
    // --------------------------------------------------------


    public void openOrderHistory() {
        driver.findElement(orderHistoryButton).click();
    }

    public String getNoOrdersMessage() {
        return driver.findElement(noOrdersMessage).getText().trim();
    }

    public void openFirstOrder() {
        driver.findElement(viewOrderButton).click();
    }

    public boolean isShippingAddressVisible() {
        return driver.findElement(shippingAddress).isDisplayed();
    }

    public boolean isProductsSectionVisible() {
        return driver.findElement(productsSection).isDisplayed();
    }

    public boolean isTotalsSectionVisible() {
        return driver.findElement(totalsSection).isDisplayed();
    }

    public boolean isOrderStatusVisible() {
        return driver.findElement(orderStatus).isDisplayed();
    }

}
