Feature: Login Feature
Background:
    Given I am on the login page
  Scenario: Successful login with valid credentials

    When I enter valid username "Adminn" and password "admin123"
    And I click the login button
    Then I should be redirected to the dashboard page "DashBoard text"

  Scenario: UnSuccessful login with Invalid Password
    When I enter valid username "Admin" and Invalid password "admin12345"
    And I click the login button
    Then I should be displayed error message "Invalid credentials"
