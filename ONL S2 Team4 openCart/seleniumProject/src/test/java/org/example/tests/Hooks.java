package org.example.tests;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import support.DriverManager;

public class Hooks {

    private final DriverManager dm;

    public Hooks(DriverManager dm) {
        this.dm = dm;
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe");

        dm.driver = new ChromeDriver(options);
        dm.driver.manage().window().maximize();
    }

    @After
    public void teardown() {
        if (dm.driver != null) {
            dm.driver.quit();
        }
    }
}
