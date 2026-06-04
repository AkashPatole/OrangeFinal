package com.util;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.driver.DriverManager;

public class WaitUtils {

    private static final Logger log = LoggerUtil.getLogger(WaitUtils.class);
    public static final long DEFAULT_TIMEOUT = 20;

    private WaitUtils() {}

    // ─── Core ────────────────────────────────────────────────

    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    private static WebDriverWait getWait(long seconds) {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
    }

    // ─── Visibility ──────────────────────────────────────────

    public static WebElement waitForElementVisible(WebElement el) {
        try {
            log.debug("Waiting for element to be visible: {}", el);
            WebElement result = getWait().until(ExpectedConditions.visibilityOf(el));
            log.debug("Element is now visible");
            return result;
        } catch (TimeoutException e) {
            log.error("Element not visible after {}s: {}", DEFAULT_TIMEOUT, el);
            throw e;
        }
    }

    public static WebElement waitForElementVisible(By locator) {
        try {
            log.debug("Waiting for element to be visible: {}", locator);
            WebElement result = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
            log.debug("Element is now visible: {}", locator);
            return result;
        } catch (TimeoutException e) {
            log.error("Element not visible after {}s: {}", DEFAULT_TIMEOUT, locator);
            throw e;
        }
    }

    public static WebElement waitForElementVisible(WebElement el, long timeoutSeconds) {
        try {
            log.debug("Waiting {}s for element to be visible: {}", timeoutSeconds, el);
            WebElement result = getWait(timeoutSeconds).until(ExpectedConditions.visibilityOf(el));
            log.debug("Element is now visible");
            return result;
        } catch (TimeoutException e) {
            log.error("Element not visible after {}s: {}", timeoutSeconds, el);
            throw e;
        }
    }

    public static WebElement waitForElementVisible(By locator, long timeoutSeconds) {
        try {
            log.debug("Waiting {}s for element to be visible: {}", timeoutSeconds, locator);
            WebElement result = getWait(timeoutSeconds).until(
                    ExpectedConditions.visibilityOfElementLocated(locator));
            log.debug("Element is now visible: {}", locator);
            return result;
        } catch (TimeoutException e) {
            log.error("Element not visible after {}s: {}", timeoutSeconds, locator);
            throw e;
        }
    }

    // ─── Clickable ───────────────────────────────────────────

    public static WebElement waitForElementClickable(WebElement el) {
        try {
            log.debug("Waiting for element to be clickable: {}", el);
            WebElement result = getWait().until(ExpectedConditions.elementToBeClickable(el));
            log.debug("Element is now clickable");
            return result;
        } catch (TimeoutException e) {
            log.error("Element not clickable after {}s: {}", DEFAULT_TIMEOUT, el);
            throw e;
        }
    }

    public static WebElement waitForElementClickable(By locator) {
        try {
            log.debug("Waiting for element to be clickable: {}", locator);
            WebElement result = getWait().until(ExpectedConditions.elementToBeClickable(locator));
            log.debug("Element is now clickable: {}", locator);
            return result;
        } catch (TimeoutException e) {
            log.error("Element not clickable after {}s: {}", DEFAULT_TIMEOUT, locator);
            throw e;
        }
    }

    public static WebElement waitForElementClickable(WebElement el, long timeoutSeconds) {
        try {
            log.debug("Waiting {}s for element to be clickable: {}", timeoutSeconds, el);
            WebElement result = getWait(timeoutSeconds).until(
                    ExpectedConditions.elementToBeClickable(el));
            log.debug("Element is now clickable");
            return result;
        } catch (TimeoutException e) {
            log.error("Element not clickable after {}s: {}", timeoutSeconds, el);
            throw e;
        }
    }

    // ─── Invisibility ────────────────────────────────────────

    public static void waitForElementInvisible(By locator) {
        try {
            log.debug("Waiting for element to disappear: {}", locator);
            getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
            log.debug("Element is no longer visible: {}", locator);
        } catch (TimeoutException e) {
            log.error("Element still visible after {}s: {}", DEFAULT_TIMEOUT, locator);
            throw e;
        }
    }

    public static void waitForElementInvisible(WebElement el) {
        try {
            log.debug("Waiting for element to disappear: {}", el);
            getWait().until(ExpectedConditions.invisibilityOf(el));
            log.debug("Element is no longer visible");
        } catch (TimeoutException e) {
            log.error("Element still visible after {}s: {}", DEFAULT_TIMEOUT, el);
            throw e;
        }
    }

    // ─── Presence in DOM ─────────────────────────────────────

    public static WebElement waitForElementPresent(By locator) {
        try {
            log.debug("Waiting for element to be present in DOM: {}", locator);
            WebElement result = getWait().until(
                    ExpectedConditions.presenceOfElementLocated(locator));
            log.debug("Element is present in DOM: {}", locator);
            return result;
        } catch (TimeoutException e) {
            log.error("Element not present in DOM after {}s: {}", DEFAULT_TIMEOUT, locator);
            throw e;
        }
    }

    // ─── Text ────────────────────────────────────────────────

    public static void waitForTextInElement(WebElement el, String text) {
        try {
            log.debug("Waiting for text '{}' to appear in element", text);
            getWait().until(ExpectedConditions.textToBePresentInElement(el, text));
            log.debug("Text '{}' is now present in element", text);
        } catch (TimeoutException e) {
            log.error("Text '{}' not found in element after {}s", text, DEFAULT_TIMEOUT);
            throw e;
        }
    }

    public static void waitForTextInElement(By locator, String text) {
        try {
            log.debug("Waiting for text '{}' in element: {}", text, locator);
            getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
            log.debug("Text '{}' is now present", text);
        } catch (TimeoutException e) {
            log.error("Text '{}' not found after {}s in: {}", text, DEFAULT_TIMEOUT, locator);
            throw e;
        }
    }

    // ─── URL ─────────────────────────────────────────────────

    public static void waitForUrlContains(String value) {
        try {
            log.debug("Waiting for URL to contain: {}", value);
            getWait().until(ExpectedConditions.urlContains(value));
            log.debug("URL now contains: {}", value);
        } catch (TimeoutException e) {
            log.error("URL did not contain '{}' after {}s", value, DEFAULT_TIMEOUT);
            throw e;
        }
    }

    public static void waitForUrlToBe(String url) {
        try {
            log.debug("Waiting for URL to be: {}", url);
            getWait().until(ExpectedConditions.urlToBe(url));
            log.debug("URL is now: {}", url);
        } catch (TimeoutException e) {
            log.error("URL did not match '{}' after {}s", url, DEFAULT_TIMEOUT);
            throw e;
        }
    }

    // ─── Page Load ───────────────────────────────────────────

    public static void waitForPageLoad() {
        try {
            log.debug("Waiting for full page load...");
            getWait().until(
                wd -> ((JavascriptExecutor) wd)
                        .executeScript("return document.readyState")
                        .equals("complete"));
            log.debug("Page load complete");
        } catch (TimeoutException e) {
            log.error("Page did not fully load within {}s", DEFAULT_TIMEOUT);
            throw e;
        }
    }

    public static void waitForPageLoad(long timeoutSeconds) {
        try {
            log.debug("Waiting {}s for full page load...", timeoutSeconds);
            getWait(timeoutSeconds).until(
                wd -> ((JavascriptExecutor) wd)
                        .executeScript("return document.readyState")
                        .equals("complete"));
            log.debug("Page load complete");
        } catch (TimeoutException e) {
            log.error("Page did not fully load within {}s", timeoutSeconds);
            throw e;
        }
    }

    // ─── Alert ───────────────────────────────────────────────

    public static void waitForAlert() {
        try {
            log.debug("Waiting for browser alert...");
            getWait().until(ExpectedConditions.alertIsPresent());
            log.debug("Alert is present");
        } catch (TimeoutException e) {
            log.error("Alert not present after {}s", DEFAULT_TIMEOUT);
            throw e;
        }
    }

    // ─── Attribute ───────────────────────────────────────────

    public static void waitForAttributeContains(WebElement el, String attribute, String value) {
        try {
            log.debug("Waiting for attribute '{}' to contain '{}' in element", attribute, value);
            getWait().until(ExpectedConditions.attributeContains(el, attribute, value));
            log.debug("Attribute '{}' now contains '{}'", attribute, value);
        } catch (TimeoutException e) {
            log.error("Attribute '{}' did not contain '{}' after {}s", attribute, value, DEFAULT_TIMEOUT);
            throw e;
        }
    }
}
