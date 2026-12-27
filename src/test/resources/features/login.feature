@login
Feature: Login
  Only people with valid credentials can enter the HR system.

  Background:
    Given I am on the login page

  @smoke
  Scenario: Log in with valid credentials
    When I log in with username "Admin" and password "admin123"
    Then the "Dashboard" page is displayed

  Scenario Outline: Login is rejected with <case>
    When I log in with username "<username>" and password "<password>"
    Then I see the login error "Invalid credentials"

    Examples:
      | case                | username       | password   |
      | a wrong password    | Admin          | admin12345 |
      | an unknown username | no-such-user-1 | admin123   |

  Scenario Outline: Login form is submitted with <case>
    When I log in with username "<username>" and password "<password>"
    Then these fields are marked as required: "<fields>"

    Examples:
      | case                 | username | password | fields             |
      | no username          |          | admin123 | Username           |
      | no password          | Admin    |          | Password           |
      | both fields empty    |          |          | Username, Password |
