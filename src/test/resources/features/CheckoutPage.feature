Feature: Checkout process
  As a customer
  I want to enter my details during checkout
  So that I can place an order successfully

  Scenario: Checking checkout fields with valid details
    Given the user is on the checkout page
    When the user enters email "sd22102001@gmail.com" and continues
    And the user chooses to ship to address
    And the user fills shipping details with firstName "Soham", lastName "Das", address "123 Main St", state "Washington", city "Seattle", zip "98101", phone "1234567890"
    Then the checkout process should proceed
