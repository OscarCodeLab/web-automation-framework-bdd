Feature: Customer

Background: Login and clicking the Customer button
Given User launch chrome browser
When User open URL "http://admin-demo.nopcommerce.com/login"
And User enters email as "admin@yourstore.com" and password "admin"
And Click on login
Then User can view DashBoard
When User click on customers Menu
And click on Customer menu Item


Scenario: Adding new Customer
And click on Add new button
Then User can view Add new Customer Page
When User enter Customer info
And Click on Save button
Then User can view confirmation message "The new customer has been added successfully."
And close browser

Scenario:: Search for customer By EmailID
And Enter the customer email
And Click Search Button
Then User be able to found the mail in the search table
And close browser

@functional
Scenario:: Search for customer By Name
And Enter the customer First name
And Enter the customer Last name
And Click Search Button
Then User should be able to find the name in the search table
And close browser