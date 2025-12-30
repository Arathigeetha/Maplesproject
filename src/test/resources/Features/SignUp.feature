@signup
Feature: User Registration
  As a new user
  I want to register on the website
  So that I can access my account
  
  @positive
  Scenario: Register with valid email
    Given I navigate to the registration page
    When I click on the Sign Up link
    And I enter email "<email>"
    And I click on the Register button
    Then I should see my username displayed
      Examples: 
      | email                    |
      | aisuanilkumar1001@gmail.com  | 
      | gourivijay1001@gmail.com  |
    
  @negative
  Scenario: Register with invalid email
    Given I navigate to the registration page
    When I click on the Sign Up link
    And I enter email "<email>"
    And I click on the Register button
    Then I should see an error message
    
      Examples: 
      | email                    |
      | rahnarahu20@gmail.com    | 
      | fusionforce6@gmail.com   |
