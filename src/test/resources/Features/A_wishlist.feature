@wishlist
Feature: Add Item to Wishlist

  Scenario: add items to wishlist
    Given User is on Maples Food website
    When User logs in with valid credentials email as "mainproject264@gmail.com" and password as "Fusion@2024"
    Then User should be successfully logged in
    Then User select a category from products
    Then User select a product brand
    Then User adds items to the wishlist
    Then User should check the wishlist count "3"
    When User navigates to the wishlist
    When User selects items name from the wishlist
    When User selects the wishlist item
    Then User clicks on the next button until a new item is visible
    Then User clicks on browse wishlist button
    Then User should take screenshot of wishlist items
