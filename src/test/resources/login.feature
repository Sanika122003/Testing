Feature: Login functionality

Scenario: Login with invalid password
Given User is on the Login page
When User enters valid username
And User enters invalid password
And User clicks on the Login button
Then User should see the error message "Your password is invalid!"
