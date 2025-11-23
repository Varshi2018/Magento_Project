Feature: Proceed to checkout

  Scenario: 
  Verify user able to fill the shipping details
   
  
   Given User click the cart icon button
    And it will navigate to the proceed to checkout page
    When User click the proceed to checkout button
    And User enter the "email", "firstname", "lastname"
    And User enter the "Streetname" and "countryname"
    When User enter the "statename", "city", "zipcode", "phone"
    Then User click the next button
