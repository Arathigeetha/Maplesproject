@checkout
Feature: User Checkout

  Scenario: checkout items from wishlist
    Given User is on Maples Food website
    When User logs in with valid credentials email as "mainproject264@gmail.com" and password as "Fusion@2024"
    Then User should be successfully logged in
    Then User should check the wishlist count "4"
    When User navigates to the wishlist
    Then User should see the wishlist page
    When User selects the wishlist item
    And User adds quantity of "3" to the cart
    And User adds items to the cart from the wishlist
    Then User should see "3" items in the cart
    When User clicks on view cart button
    Then User should be directed to the cart page
    Then User proceeds to checkout
