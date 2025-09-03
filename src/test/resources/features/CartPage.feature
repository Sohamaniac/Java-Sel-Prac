Feature: Cart Page functionality
    Scenario:  Interacting with CartPage and move to CheckOutPage
        Given I am on Cart Page
        When The user clicks See Details on the cart page
        Then The user closes the product details modal
        When The user clicks Return Policy on the cart page
        Then The user closes the return policy modal
        Then The user proceeds to checkout
        Then The user moves to checkout from cart page