#google feature program
Feature:

Scenario: validate google search page is working

Given browser is open
And user is on google search page
When user enters a text in search page
Then user is navigated to search results




