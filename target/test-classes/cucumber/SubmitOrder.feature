Feature: Purchase the order from Ecomerce Website 

   Background:
   Given I landed on Ecommerce Page 

@Regression
  Scenario Outline: Positive Test of submitting the order
 
    Given Logged in with username <name> and password <password>
    When I add product <productName> to cart
    And Checkout <productName> and submit the order
    Then "Thankyou for the order." message is displayed on ConfirmationPage

  Examples:
    | name                    | password   | productName  |
    | contactmea@gmail.com    | Swaraj@123 | ZARA COAT 3  |