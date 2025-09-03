Feature: Product Listing Page functionality

    Scenario: Interacting with the product listing page
        Given I am on the Product Detail Page
        And I select Blue color
        And I select size M
        And I select quantity "2"
        And I click Add to Bag
        Then I click View Bag
