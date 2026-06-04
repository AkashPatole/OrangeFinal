@login
Feature: Login Functionality

  Background: Navigate to Login Page
    Given User navigate to login page "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"

  # ─────────────────────────────────────────────
  # POSITIVE SCENARIOS
  # ─────────────────────────────────────────────
  @positive @smoke
  Scenario: Successful login with valid credentials
    When user enters username "Admin" password "admin123"
    And clicks on login button
    Then user is redirected to the Dashboard page

  # ─────────────────────────────────────────────
  # NEGATIVE SCENARIOS
  # ─────────────────────────────────────────────
  @negative @smoke
  Scenario: Login with invalid username and valid password
    When user enters username "InvalidUser" password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And user should see error message "Invalid credentials"

  @negative @smoke
  Scenario: Login with valid username and invalid password
    When user enters username "Admin" password "wrongpassword"
    And clicks on login button
    Then user should remain on the login page
    And user should see error message "Invalid credentials"

  @negative
  Scenario: Login with invalid username and invalid password
    When user enters username "wronguser" password "wrongpassword"
    And clicks on login button
    Then user should remain on the login page
    And user should see error message "Invalid credentials"

  @negative
  Scenario: Login with blank username and valid password
    When user enters only password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And error message should be displayed

  @negative
  Scenario: Login with valid username and blank password
    When user enters only username "Admin"
    And clicks on login button
    Then user should remain on the login page
    And error message should be displayed

  @negative
  Scenario: Login with both fields empty
    When user leaves username and password empty
    And clicks on login button
    Then user should remain on the login page
    And error message should be displayed

  @negative
  Scenario: Login with username containing spaces
    When user enters username "  Admin  " password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And error message should be displayed

  @negative
  Scenario: Login with SQL injection in username
    When user enters username "' OR '1'='1" password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And error message should be displayed

  @negative
  Scenario: Login with special characters in username
    When user enters username "Admin@#$%" password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And error message should be displayed

  # ─────────────────────────────────────────────
  # CASE SENSITIVITY
  # ─────────────────────────────────────────────
  @negative @casesensitivity
  Scenario: Login with username in lowercase
    When user enters username "admin" password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And user should see error message "Invalid credentials"

  @negative @casesensitivity
  Scenario: Login with username in uppercase
    When user enters username "ADMIN" password "admin123"
    And clicks on login button
    Then user should remain on the login page
    And user should see error message "Invalid credentials"

  # ─────────────────────────────────────────────
  # DATA DRIVEN — multiple credentials via Scenario Outline
  # ─────────────────────────────────────────────
  @negative @datadriven
  Scenario Outline: Login with multiple invalid credential combinations
    When user enters username "<username>" password "<password>"
    And clicks on login button
    Then user should remain on the login page
    And user should see error message "<errorMessage>"

    Examples:
      | username  | password  | errorMessage        |
      | wronguser | admin123  | Invalid credentials |
      | Admin     | wrongpass | Invalid credentials |
      | wronguser | wrongpass | Invalid credentials |
      | 12345     | admin123  | Invalid credentials |
      | Admin     | 12345     | Invalid credentials |
