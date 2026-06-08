Feature: Order a cake for birthday party

    Scenario Outline: As a user i am able to oder a birthday cake successfully.
    Given : I am on google home page <arg0>
    When I am on google home page and able to accept cookies
    And  As a user i am able to search in text
    And click on google search
    And As a user i am navigated to the cake box website and able to accept cookies
    And Click on cakes
    And Select birtday
    And Select Hazelnut Speculoos Bliss
    And Select Size and serving
    And Select 8" serving
    And  Click on add to basket
    And Add  text address field as postcode and select from dropdown
    And Click enter
    And Click to Add to basket
    Then item should be added in to the basket
    Examples:
    | arg0                     |
    | "https://www.google.com" |
