@google @smoke
Feature: Google Search Functionality

  Background:
    Given user is on Google homepage

  @valid-search
  Scenario Outline: Search with valid keywords
    When user searches for "<keyword>"
    Then search results page should be displayed
    And at least 5 search results should appear
    And results should contain "<contain_text>"

    Examples:
      | keyword             | contain_text             |
      | Selenium WebDriver  | Selenium                 |
      | Cucumber BDD        | Cucumber                 |
      | Test Automation     | automation               |
      | xAI Grok            | Grok                     |

  @invalid-search
  Scenario: Search with special characters
    When user searches for "@#$%^&*()"
    Then search results page should be displayed
    And results should show "did you mean" or no results message