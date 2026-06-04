package com.driver;

import org.openqa.selenium.WebDriver;

public class WebDriverFactory {

    private WebDriverFactory() {}

    public static void initDriver(String browser) {
        WebDriver driver = BrowserFactory.valueOf(browser.toUpperCase()).createDriver();
        DriverManager.setDriver(driver);
        DriverManager.getDriver().manage().window().maximize();
    }

    public static void quitDriver() {
        DriverManager.quitDriver();
    }
}
