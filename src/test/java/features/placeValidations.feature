Feature: Validating Place APIs

#  Scenario: Verify if Place is being successfully added using AddPlace API
#    Given add place payload
#    When user calls "addPlaceAPI" with "post" http request
#    Then the api call is success and status code 200
#    And "status" in response body is "OK"

  Scenario Outline: Verify if Place is being successfully added using AddPlace API with multiple dataset
    Given add place payload with "<name>" and "<language>" and "<address>"
    When user calls "addPlaceAPI" with "post" http request
    Then the api call is success and status code 200
    And "status" in response body is "OK"
    And verify place_id created maps to "<name>" using "getPlaceAPI"

    Examples:
    |name       |language    |address       |
    |Vikram     |Hindi       |Vaishali nagar|
#    |Ram        |English     |Kanak Vihar   |

  Scenario: Verify if delete place functionality is working
    Given delete place payload
    When user calls "deletePlaceAPI" with "post" http request
    Then the api call is success and status code 200
    And "status" in response body is "OK"