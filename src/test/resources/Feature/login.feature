Feature: Login to Magento2 demo site

  Scenario: Verify user is able to login with valid credentials
   
    Given User is on the magento2demo home page
    Given User launch the browser "https://magento2demo.firebearstudio.com/"
    When User clicks on the "Sign In" button
    And User enters valid email "testuser@gmail.com" and password "Test@123"
    And User clicks on the "Sign In" button
    Then User should be successfully logged in and redirected to the dashboard
   