package com.stepdefinations;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.apache.logging.log4j.Logger;

import com.driver.DriverManager;
import com.pages.LoginPage;
import com.util.LoggerUtil;
import com.util.WaitUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private static final Logger log = LoggerUtil.getLogger(LoginSteps.class);
    private final LoginPage loginPage = new LoginPage();

    // ─── Given ───────────────────────────────────────────────

    @Given("User navigate to login page {string}")
    public void user_navigate_to_login_page(String url) {
        log.info("Navigating to URL: {}", url);
        DriverManager.getDriver().get(url);
        WaitUtils.waitForPageLoad();
        log.info("Login page loaded successfully");
    }

    // ─── When ────────────────────────────────────────────────

    @When("user enters username {string} password {string}")
    public void user_enters_username_password(String uname, String upass) {
        log.info("Entering login credentials");
        log.debug("Username: {}", uname);
        log.debug("Password: [PROTECTED]");
        loginPage.login(uname, upass);
    }

    @When("clicks on login button")
    public void clicks_on_login_button() {
        log.info("Clicking login button");
        loginPage.clickLoginButton();
    }

    @When("user enters only username {string}")
    public void user_enters_only_username(String uname) {
        log.info("Entering only username: {}", uname);
        loginPage.enterUsername(uname);
    }

    @When("user enters only password {string}")
    public void user_enters_only_password(String upass) {
        log.info("Entering only password: [PROTECTED]");
        loginPage.enterPassword(upass);
    }

    @When("user leaves username and password empty")
    public void user_leaves_username_and_password_empty() {
        log.info("Leaving username and password fields empty");
        // Fields are empty by default — just log and proceed
    }

    // ─── Then ────────────────────────────────────────────────

    @Then("user is redirected to the Dashboard page")
    public void user_is_redirected_to_the_dashboard_page() {
        log.info("Verifying successful login — checking for dashboard URL");
        WaitUtils.waitForUrlContains("dashboard");
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        assertTrue(currentUrl.contains("dashboard"),
                "Login failed — dashboard URL not loaded. Actual: " + currentUrl);
        log.info("Login successful — dashboard loaded: {}", currentUrl);
    }

    @Then("user should see error message {string}")
    public void user_should_see_error_message(String expectedError) {
        log.info("Verifying error message: '{}'", expectedError);
        String actualError = loginPage.getErrorMessage();
        log.debug("Actual error message: '{}'", actualError);
        assertEquals(actualError, expectedError,
                "Error message mismatch. Expected: '" + expectedError
                + "' | Actual: '" + actualError + "'");
        log.info("Error message verified successfully");
    }

    @Then("user should remain on the login page")
    public void user_should_remain_on_the_login_page() {
        log.info("Verifying user remains on login page");
        WaitUtils.waitForPageLoad();
        assertTrue(loginPage.isLoginPageDisplayed(),
                "Expected to remain on login page but login title not found");
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        assertFalse(currentUrl.contains("dashboard"),
                "User was unexpectedly redirected to dashboard");
        log.info("Confirmed: user is still on login page");
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        log.info("Verifying that an error message is displayed");
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Expected error message to be displayed but it was not found");
        log.info("Error message is displayed as expected");
    }
}
