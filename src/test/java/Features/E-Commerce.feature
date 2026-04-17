Feature: End-To-End Purchase Flow

  @e2e
  Scenario: Full purchase flow from login to order confirmation
    Given I am on the SauceDemo login page
    When I enter username "standard_user" and password "secret_sauce"
    And I click the login button
    Then I should be redirected to the product page

    When I add item at position "1" to the cart
    Then the cart badge should show "1"

    When I click the cart icon
    Then I should see "1" item in the cart

    When I click the Checkout button
    And I fill in checkout info with first name "Kishor" last name "Pawar" and postal code "422605"
    Then I should be on the checkout overview page

    When I click Finish
    Then the confirmation message should contain "Thank you"

    When I click Back to Home
    Then I should be redirected to the product pages


