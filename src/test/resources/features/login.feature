@LoginTests
Feature: Authentication

  @ValidCredentials
  Scenario Outline: Successful login
    Given the user is on the login page
    When the user enters an email as "<email>"
    And the user enters a password as "<password>"
    And clicks on the login button
    Then the user should see a success message

    Examples:
      | email                         | password        |
      | oussama@gmail.com  | 123456789  |


  @InvalidCredentials
  Scenario Outline: Failed login
    Given the user is on the login page
    When the user enters an email as "<email>"
    And the user enters a password as "<password>"
    And clicks on the login button
    Then the user should see an error message

    Examples:
      | email           | password   |
      | oussama@gmail.com  | wrongpass  |
      | admin@gmail.com | 123456789    |
