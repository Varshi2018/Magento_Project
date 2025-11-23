Feature: Add a product to the cart

  Scenario: Verify user can add a product to the shopping cart
   
    Given User click the what'snew menu button
    When User selects the first product and navigate to the product page
    And User chooses size "M" and color "Black"
    And User clicks on "Add to Cart"
    Then Product should be added successfully to the cart
