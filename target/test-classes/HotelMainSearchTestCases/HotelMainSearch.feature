Feature: Hotel Search Functionality
  As a user,
  I want to search for hotels with various criteria including multiple rooms
  So that I can find appropriate accommodations for all guests

  Background:
    Given User is already logged in with valid "username" and "password"
    And   User navigate on the "Hotel Search" page

  @Search
  Scenario Outline: Hotel search with valid destination, city, guests, and rooms
    Given I have selected "<destination>" as destination and "<city>" as city
    And I have entered "<checkIn>" as the Check In date and "<nights>" nights
    And I have selected "<adults1>" adults, "<children1>" children, and "<infants1>" infants for Room 1
    When I click the "Add Another Room" button
    And I have selected "<adults2>" adults, "<children2>" children, and "<infants2>" infants for Room 2
    And I click the "Search" button
    Then I should see search results for "<city>" in "<destination>" from "<checkIn>" to "<checkOut>"
    And the guest count should reflect:
      | Room  | Adults    | Children    | Infants    |
      | 1     | <adults1> | <children1> | <infants1> |
      | 2     | <adults2> | <children2> | <infants2> |

    Examples:
      | destination | city      | checkIn      | nights | checkOut     | adults1 | children1 | infants1 | adults2 | children2 | infants2 |
      | Indonesia   | Lombok    | 15-Aug-2025  | 3      | 18-Aug-2025  | 2       | 1         | 0        | 1       | 0         | 0        |
      | Indonesia   | komodo    | 10-Jan-2026  | 3      | 13-Jan-2026  | 1       | 0         | 1        | 2       | 1         | 0        |

  @DateLogic
  Scenario Outline: Check Out date auto-calculation based on check‑in and nights
    Given I have entered "<checkIn>" as the Check In date
    When I change the number of nights to "<nights>"
    Then the Check Out date should automatically update to "<checkOut>"

    Examples:
      | checkIn      | nights | checkOut     |
      | 01-Aug-2025  | 7      | 08-Aug-2025  |
      | 27-Jul-2025  | 5      | 01-Aug-2025  |

  @Error @Validation
  Scenario Outline: Invalid or missing search inputs yield appropriate error
    Given I have selected "<destination>" as destination and "<city>" as city
    And I have entered "<checkIn>" as the Check In date and "<nights>" nights
    And I have selected "<adults>" adults, "<children>" children, and "<infants>" infants
    When I click the "Search" button
    Then I should see error message "<errorMessage>"
    And I should remain on the "Hotel Search" page

    Examples:
      | destination | city    | checkIn      | nights | adults | children | infants | errorMessage                                      |
      |             |         | 27-Jul-2025  | 1      | 2      | 0        | 0       | Please select a Destination and City              |
      | Indonesia   | Bali    | 27-Jul-2025  |        | 2      | 0        | 0       | Please enter the number of nights                 |
      | Indonesia   | Gili    | 27-Jul-2025  | 366    | 2      | 0        | 0       | Number of nights exceeds the maximum allowed      |
