Feature: Interacting with PLP

  Scenario: Features in Product Listing Page
    And I filter results by Men category
    And I sort the results by Newest
    And I open Quick Look for the first product
    And I close the Quick Look modal
    Then I click the first product to go to PDP
    And I select a product from search results