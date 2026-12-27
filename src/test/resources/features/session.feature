@session
Feature: Session
  HR data is only reachable while a user is logged in.

  @smoke
  Scenario: Log out
    Given I am logged in as an administrator
    When I log out
    Then the login page is displayed

  Scenario: The dashboard is protected from visitors who are not logged in
    When I open the dashboard without logging in
    Then the login page is displayed
