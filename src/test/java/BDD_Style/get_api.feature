Feature: Feature to test GET API  

Scenario: Check whether the GET API retrieves data
Given A list of details are available
When user sends the GET request
Then data should be retrieved 
Then status code and status line should be validated   