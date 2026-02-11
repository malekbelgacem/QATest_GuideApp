@SignupTests
Feature: User Registration (Sign Up)
  As a new user
  I want to create an account
  So that I can access the platform

  Background:
    Given the user is on the signup page


  @ValidSignup
  Scenario Outline: Successful user registration
    When the user enters a firstname "<firstname>"
    And the user enters a lastname "<lastname>"
    And the user enters a signup email "<email>"
    And the user enters a signup password "<password>"
    And the user enters a niveau "<niveau>"
    And the user enters a birth date "<birthdate>"
    And the user clicks on the signup button
    Then a success signup message should appear

    Examples:
      | firstname | lastname | email                     | password     | niveau        | birthdate   |
      | Karim     | Ben Ali  | karim.benali@test.com     | P@ssword123  | 2ème Science  | 2001-06-12  |



  @InvalidSignupEmail
  Scenario Outline: Registration fails due to existing email
    When the user enters a firstname "<firstname>"
    And the user enters a lastname "<lastname>"
    And the user enters a signup email "<email>"
    And the user enters a signup password "<password>"
    And the user enters a niveau "<niveau>"
    And the user enters a birth date "<birthdate>"
    And the user clicks on the signup button
    Then an error signup message should appear

    Examples:
      | firstname | lastname | email                     | password  | niveau       | birthdate   |
      | Sami      | Test     | karim.benali@test.com     | Test1234 | 3ème Info    | 2000-09-01  |



  @InvalidSignupMissing
  Scenario Outline: Registration fails due to missing required fields
    When the user enters a firstname "<firstname>"
    And the user enters a lastname "<lastname>"
    And the user enters a signup email "<email>"
    And the user enters a signup password "<password>"
    And the user enters a niveau "<niveau>"
    And the user enters a birth date "<birthdate>"
    And the user clicks on the signup button
    Then an error signup message should appear

    Examples:
      | firstname | lastname | email | password | niveau | birthdate |
      |           |          |       |          |        |           |
