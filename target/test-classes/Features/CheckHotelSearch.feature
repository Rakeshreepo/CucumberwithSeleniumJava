Feature: Hotel Search Filters

  Background: 
    Given User is already logged in with valid credential and navigate on the Hotel Search page
    Given User select destination "Indonesia"
    Given User select City "Bali"
    Given Click on Search CTA 

  Scenario Outline: Filter hotels using room status, budget category, star rating, room category, and location
    When the user selects room status "<roomStatus>"
    And the user selects budget category "<budgetCategory>"
    And the user selects star rating "<starRating>"
    And the user selects room category "<roomCategory>"
    And the user selects location "<location>"
    Then the search results should display only hotels that satisfy

  Examples:
    | roomStatus       | budgetCategory        | starRating | roomCategory       | location    |
    | All Hotels       | USD 1 - 500           | 0          | Ocean View room    | Benoa       |
    | Available Hotels | USD 501 - 1000        | 2          | Room               | Gianyar     |
    | Available Hotels | USD 1501 - 2000       | 3          | Four Bedroom Villa | Nusa Dua    |
    | All Hotels       | More than USD 2000    | 0          | Family room        | Jimbaran    |
