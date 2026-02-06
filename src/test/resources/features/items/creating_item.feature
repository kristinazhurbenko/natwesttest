Feature: Create an item

  Scenario: Verify an item can be created
    Given a "Apple MacBook Pro 16" item
    And is a "Intel Core i9" CPU model
    And has a price of "1849.99"
    When the request to add the item is made
    Then a 200 response code is returned
    And a "Apple MacBook Pro 16" is created

  Scenario: Ability to return an item
    Given a "Apple MacBook Pro 16" item
    And the item is created
    When the request to get "Apple MacBook Pro 16" is made
    Then a 200 response code is returned
    And the response contains "Apple MacBook Pro 16"

  Scenario: Ability to list multiple items
    When the request to list items with ids "3", "5" and "10" is made
    Then a 200 response code is returned
    And the response contains:
      | name                    |
      | Apple iPhone 12 Pro Max |
      | Samsung Galaxy Z Fold2  |
      | Apple iPad Mini 5th Gen |

  Scenario: Fail to create item with invalid price format
    When following bad request is sent:
    """
      {
      "name": "",
      "data": {
          "year": 2019,
          "price": 123asd,
          "CPU model": "Intel Core i9",
          "Hard disk size": "1 TB"
      }
      }
    """
    Then a 400 response code is returned

  Scenario: Retrieving a non-existent item returns 404
    When the request to get item with id "BlaBlaBla" is made
    Then a 404 response code is returned
