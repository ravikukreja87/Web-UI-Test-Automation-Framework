# src/test/resources/features/login.feature
@smoke
Feature: User Login

  Scenario Outline: Valid login with different users
    Given user navigates to login page
    When user enters username "<username>" and password "<password>"
    And clicks on login button
    Then user should be logged in successfully

    Examples:
      | username         | password    |
      | standard_user    | secret_sauce|
      | problem_user     | secret_sauce|