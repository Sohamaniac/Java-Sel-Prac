Feature: TJX Homepage Navigation and Search

  Scenario: Navigate to TJ Maxx and search for a product
    Given I am on the TJX homepage
    When I navigate to the TJ Maxx site
    And I search for "sweatshirt"
    Then I am on SearchResultPage
    
