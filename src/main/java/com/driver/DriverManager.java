package com.driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver dv) {
        driver.set(dv);
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
        }
        driver.remove();
    }
}
