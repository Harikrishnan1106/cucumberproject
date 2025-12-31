Feature: Login Feature
 As a registered user
 I want to login into the application
 So that I can access protected resources

  Background:
    Given user launches the application

  @smoke
  Scenario: Successful login with valid credentials
    Given user is on login page
    When user logs in with username "hariadmin123@gmail.com" and password "admin123"
    Then user should see the dashboard "hariadmin123@gmail.com"

  @smoke
  Scenario: Successful login with invalid credentials
    Given user is on login page
    When user logs in with invalid username "hariad123@gmail.com" and invalid password "admin123"
    Then user should not see the dashboard
