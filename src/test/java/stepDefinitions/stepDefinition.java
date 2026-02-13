package stepDefinitions;

import APIResources.APIResources;
import TestData.TestDataBuilder;
import Utils.JsonPathReader;
import Utils.RequestBuilder;
import Utils.ResponseValidator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import java.io.IOException;
import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class stepDefinition extends RequestBuilder {

    TestDataBuilder testDataBuilder = new TestDataBuilder();
    RequestSpecification requestSpec;
    ResponseSpecification responseSpec;
    Response response;
    ResponseValidator responseValidator = new ResponseValidator();
    static String place_id;

    @Given("add place payload")
    public void add_place_payload() throws IOException {
        requestSpec = given().spec(requestSpecification()).body(testDataBuilder.addPlacePayload());
    }
    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String resource, String httpMethod) {
        APIResources res = APIResources.valueOf(resource);
        if (httpMethod.equalsIgnoreCase("POST")) {
            response = requestSpec.when().post(res.getResource());
        } else if (httpMethod.equalsIgnoreCase("GET")) {
            response = requestSpec.when().get(res.getResource());
        } else if (httpMethod.equalsIgnoreCase("PUT")) {
            response = requestSpec.when().put(res.getResource());
        } else if (httpMethod.equalsIgnoreCase("DELETE")) {
            response = requestSpec.when().delete(res.getResource());
        }
    }
    @Then("the api call is success and status code {int}")
    public void the_api_call_is_success_and_status_code(Integer statusCode) {
        response = response
                .then()
                .spec(responseValidator.responseSpecification())
                .extract()
                .response();
        assertEquals(response.getStatusCode(), statusCode.intValue());
    }
    @Then("{string} in response body is {string}")
    public void in_response_body_is(String keyValue, String expectedValue) {
        assertEquals(JsonPathReader.getJsonPath(response, keyValue),expectedValue);
    }

    @Given("add place payload with {string} and {string} and {string}")
    public void add_place_payload_with_and_and(String name, String language, String address) throws IOException {
        requestSpec = given().spec(requestSpecification()).body(testDataBuilder.addPlacePayloadUserSpecificData(name, language, address));
    }

    @Then("verify place_id created maps to {string} using {string}")
    public void verify_place_id_created_maps_to_using(String expectedName, String resourceName) throws IOException {
        place_id = JsonPathReader.getJsonPath(response, "place_id");
        requestSpec = given().spec(requestSpecification()).queryParam("place_id",place_id);
        user_calls_with_http_request(resourceName, "GET");
        String actualName = JsonPathReader.getJsonPath(response, "name");
        assertEquals(actualName, expectedName);
    }

    @Given("delete place payload")
    public void delete_place_payload() throws IOException {
        requestSpec = given().spec(requestSpecification()).body(testDataBuilder.deletePlaceAPIPayload(place_id));

    }
}
