Feature: Login

Scenario: Successful login with valid Credntial
Given User launch chrome browser
When User open URL "http://admin-demo.nopcommerce.com/login"
And User enters email as "admin@yourstore.com" and password "admin"
And Click on login
Then Page Title should be "Dashboard / nopCommerce administration"
When User click on log out link 
Then Page Title should be "nopCommerce demo store. Login"
And close browser


Scenario Outline: Successful login Data Driven
  Given User launch chrome browser
  When User open URL "http://admin-demo.nopcommerce.com/login"
  And User enters email as "<email>" and password "<password>"
  And Click on login
  Then Page Title should be "Dashboard / nopCommerce administration"
  When User click on log out link 
  Then Page Title should be "nopCommerce demo store. Login"
  And close browser

Examples:
  | email                | password |
  | admin@yourstore.com  | admin    |
  | admin@yourstore.com  | admin123 |
