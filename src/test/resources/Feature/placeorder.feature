Feature: Place order

  Scenario:
Verify User able to place the order

    Given User is on the shippind and payment review page
    When User click the next button it will navigate to the place order page
    And User  check the address and shipping details
    And User click the place order button
    Then User order placed sucesfully
