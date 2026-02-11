@ModifierUserTests
Feature: Modify an existing user


  @ValidUpdate
  Scenario Outline: Successful modification of user information
    Given the admin is on the modify user page with id "<id>"
    When the admin updates user firstname to "<firstname>"
    And the admin updates user lastname to "<lastname>"
    And the admin updates user email to "<email>"
    And the admin updates user password to "<password>"
    And the admin updates user niveau to "<niveau>"
    And the admin updates user birth date to "<birthdate>"
    And the admin updates user role to "<role>"
    And the admin clicks the save modifications button
    Then a success user modify message should appear

    Examples:
      | id | firstname | lastname  | email             | password   | niveau      | birthdate   | role |
      | 21 | Malek     | BenSalah  | malek2@gmail.com  | NewPass123 | 2eme_info   | 2001-05-15  | USER |


  @InvalidUpdateEmail
  Scenario Outline: Modification fails due to an existing email
    Given the admin is on the modify user page with id "<id>"
    When the admin updates user firstname to "<firstname>"
    And the admin updates user lastname to "<lastname>"
    And the admin updates user email to "<email>"
    And the admin updates user password to "<password>"
    And the admin updates user niveau to "<niveau>"
    And the admin updates user birth date to "<birthdate>"
    And the admin updates user role to "<role>"
    And the admin clicks the save modifications button
    Then an error user modify message should appear

    Examples:
      | id | firstname | lastname | email                 | password | niveau    | birthdate  | role |
      | 29 | Malek     | Test     | karim.benali@test.com | azerty12 | 2eme_eco  | 2000-10-10 | USER |


  @InvalidUpdateMissing
  Scenario Outline: Modification fails due to missing required fields
    Given the admin is on the modify user page with id "<id>"
    When the admin updates user firstname to "<firstname>"
    And the admin updates user lastname to "<lastname>"
    And the admin updates user email to "<email>"
    And the admin updates user password to "<password>"
    And the admin updates user niveau to "<niveau>"
    And the admin updates user birth date to "<birthdate>"
    And the admin updates user role to "<role>"
    And the admin clicks the save modifications button
    Then an error user modify message should appear

    Examples:
      | id | firstname | lastname | email | password | niveau | birthdate | role |
      | 11 |           |          |       |          |        |           |      |
