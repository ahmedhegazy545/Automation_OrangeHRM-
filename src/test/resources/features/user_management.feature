@admin
Feature: User management
  Administrators can find and add system users.

  Background:
    Given I am logged in as an administrator
    And I am on the user management page

  @smoke
  Scenario: Search for an existing user
    When I search for the username "Admin"
    Then only the user "Admin" is listed

  Scenario: Search for a user that does not exist
    When I search for the username "no-such-user-1"
    Then no records are found

  Scenario: Open the form to add a user
    When I choose to add a user
    Then the "Add User" form is displayed
