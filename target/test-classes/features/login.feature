Feature: Login functionality

  Scenario: Valid login
    Given user is on home page
    When user clicks on Login_signup button
    When user enters username and password
    Then user should be logged in successfully
