Feature: Buy Book Feature
 As a logged-in user
 I want to buy a Book
 So that I can place an order

  Background:
    Given user launches the application
    When user is on login page
    And user logs in with username "hariadmin123@gmail.com" and password "admin123"
    Then user should see the dashboard "hariadmin123@gmail.com"

  Scenario: Buy a book Successfully
    When user navigates to Books Category
    And user selects the book
    And user adds the books to cart
    And user proceeds to checkout
    Then user should be place the order Successfully
