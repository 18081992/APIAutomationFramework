Feature: Validation Place API

  @AddPlace
  Scenario Outline: Verify if place is being successfully added using AddPlaceAPI
    Given Add Place Payload with "<name>" and "<language>" and "<address>"
    When user calls "AddPlaceAPI" with "post" http request
    Then the API call is success with status code 200
    And "status" in the response body is "OK"
    And "scope" in the response body is "APP"
    And verify place_Id created maps to "<name>" using "getPlaceAPI"

    Examples:
      | name         | language        | address |
      | AA House     | English         | Pune    |
     # | BB House     | Marathi         | Mumbai  |

  @DeletePlace
  Scenario: Verify if place is being successfully Deleted using deletePlaceAPI
    Given DeletePlace Payload
    When user calls "deletePlaceAPI" with "post" http request
    Then the API call is success with status code 200
    And "status" in the response body is "OK"