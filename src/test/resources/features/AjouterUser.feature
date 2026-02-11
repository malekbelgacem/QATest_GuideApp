@AddUserTests
Feature: Add User Functionality

  @ValidAddUser
  Scenario Outline: Successful user addition
    Given the admin is on the add user page
    When the admin enters user firstname "<nom>"
    And the admin enters user lastname "<prenom>"
    And the admin enters user email "<email>"
    And the admin enters user password "<password>"
    And the admin selects user niveau "<niveau>"
    And the admin enters user birth date "<dateNaissance>"
    And the admin selects user role "<role>"
    And the admin clicks the add user button
    Then a success user added message should appear

    Examples:
      | nom     | prenom | email                     | password   | niveau       | dateNaissance | role |
      | asil   | BenAli | asil.benali@example.com  | pass12345  | 2eme_info    | 2000-05-10    | USER |


  @InvalidAddUser
  Scenario Outline: Failed user addition
    Given the admin is on the add user page
    When the admin enters user firstname "<nom>"
    And the admin enters user lastname "<prenom>"
    And the admin enters user email "<email>"
    And the admin enters user password "<password>"
    And the admin selects user niveau "<niveau>"
    And the admin enters user birth date "<dateNaissance>"
    And the admin selects user role "<role>"
    And the admin clicks the add user button
    Then an error user added message should appear

    Examples:
      | nom   | prenom | email          | password | niveau       | dateNaissance | role |
      | leila |        | invalid-email  | 123      | 2eme_info    | 2005-10-30    | USER |
      | Test  | User   | test@mail.com  | 123456   |              | 2004-11-22    | USER |
