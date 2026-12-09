Feature: Validating Place API's
@AddPlace
  Scenario Outline: Verify if place is getting successfully added using AddPlaceAPI
    Given Add place Payload with "<name>" "<language>" "<address>"
    When user calls "AddPlaceAPI" with "POST" http request
    Then the API call is success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_Id created maps to "<name>" using "getPlaceAPI"
    
  Examples:
  |name     | language |address          |
  |BethHaren| English  |1103 HIDDEN RIDGE|
#  |SHouse   |Spanish   |1105 Hidden rrdf |
@DeletePlace
Scenario Outline: Verify place is deleted successfully
    Given Delete Place Payload
    When user calls "deletePlaceAPI" with "POST" http request
    Then the API call is success with status code 200
    And "status" in response body is "OK" 
        
