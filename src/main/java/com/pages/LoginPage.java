package com.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.driver.DriverManager;
import com.util.LoggerUtil;
import com.util.WaitUtils;

public class LoginPage {

    private static final Logger log = LoggerUtil.getLogger(LoginPage.class);

    // ─── Locators ────────────────────────────────────────────

    @FindBy(xpath = "//input[@placeholder='Username']")
    private WebElement username;

    @FindBy(xpath = "//input[@placeholder='Password']")
    private WebElement password;

    @FindBy(xpath = "//button[contains(@type,'submit')]")
    private WebElement submitBtn;

    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
    private WebElement errorMessage;

    @FindBy(xpath = "//div[@class='oxd-form-row']//span[contains(@class,'oxd-input-field-error-message')]")
    private WebElement fieldErrorMessage;

    @FindBy(xpath = "//h5[contains(@class,'oxd-text--h5')]")
    private WebElement loginTitle;

    // ─── Constructor ─────────────────────────────────────────

    public LoginPage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    // ─── Actions ─────────────────────────────────────────────

    /**
     * Enter username into the username field.
     */
    public void enterUsername(String name) {
        log.debug("Entering username: {}", name);
        WaitUtils.waitForElementVisible(username);
        username.clear();
        username.sendKeys(name);
    }

    /**
     * Enter password into the password field.
     */
    public void enterPassword(String pass) {
        log.debug("Entering password: [PROTECTED]");
        WaitUtils.waitForElementVisible(password);
        password.clear();
        password.sendKeys(pass);
    }

    /**
     * Enter credentials — username and password.
     */
    public void login(String name, String pass) {
        enterUsername(name);
        enterPassword(pass);
        log.info("Credentials entered successfully");
    }

    /**
     * Click the Login/Submit button.
     */
    public void clickLoginButton() {
        log.debug("Clicking login button");
        WaitUtils.waitForElementClickable(submitBtn);
        submitBtn.click();
        log.info("Login button clicked");
    }

    /**
     * Full login action — enter credentials and click submit.
     */
    public void doLogin(String name, String pass) {
        login(name, pass);
        clickLoginButton();
    }

    // ─── Validations ─────────────────────────────────────────

    /**
     * Get the error message text shown on invalid login.
     */
    public String getErrorMessage() {
        log.debug("Fetching error message text");
        WaitUtils.waitForElementVisible(errorMessage);
        return errorMessage.getText();
    }

    /**
     * Check if error message is displayed.
     */
    public boolean isErrorMessageDisplayed() {
        try {
            WaitUtils.waitForElementVisible(errorMessage, 5);
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            log.debug("Error message not displayed");
            return false;
        }
    }

    /**
     * Check if login page title is visible — confirms we are on login page.
     */
    public boolean isLoginPageDisplayed() {
        try {
            WaitUtils.waitForElementVisible(loginTitle, 5);
            return loginTitle.isDisplayed();
        } catch (Exception e) {
            log.debug("Login title not visible");
            return false;
        }
    }

    /**
     * Check if username field is empty (for blank field validation).
     */
    public boolean isUsernameFieldEmpty() {
        return username.getAttribute("value").isEmpty();
    }

    /**
     * Check if password field is empty (for blank field validation).
     */
    public boolean isPasswordFieldEmpty() {
        return password.getAttribute("value").isEmpty();
    }
}
