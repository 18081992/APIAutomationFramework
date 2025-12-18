package stepDefinition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.runner.Request;
import pojo.AddPlace;
import pojo.Location;
import resources.APIResources;
import resources.TestDataBuilder;
import resources.Utils;

import static org.junit.Assert.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class StepDefinition extends Utils {
    RequestSpecification requestSpecification;
    Response response;
    TestDataBuilder testDataBuilder =  new TestDataBuilder();
    static String place_id;

    @Given("Add Place Payload with {string} and {string} and {string}")
    public void addPlacePayloadWithAndAnd(String name, String language, String address) throws IOException {
        requestSpecification = given().spec(requestSpecification())
                .body(testDataBuilder.addPlacePayload(name,language,address));
    }

    @When("user calls {string} with {string} http request")
    public void userCallsWithHttpRequest(String resource, String requestType) {
        APIResources apiResource=APIResources.valueOf(resource);
        System.out.println("API Name: "+apiResource.getResource());
        if(requestType.equalsIgnoreCase("post")) {
            response = given().spec(requestSpecification)
                    .when().post(apiResource.getResource()).
                    then().spec(responseSpecification()).extract().response();
        }else if(requestType.equalsIgnoreCase("get")) {
            response = given().spec(requestSpecification)
                    .when().get(apiResource.getResource()).
                    then().spec(responseSpecification()).extract().response();
        }
        System.out.println(response.asString());
    }

    @Then("the API call is success with status code {int}")
    public void the_api_call_is_success_with_status_code(Integer statusCode) {
        assertEquals(200, response.getStatusCode());
    }

    @Then("{string} in the response body is {string}")
    public void is_response_body_is(String key, String expectedValue) {
        assertEquals(expectedValue,getJsonPath(response,key));
        System.out.println("**************************************");
    }

    @And("verify place_Id created maps to {string} using {string}")
    public void verifyPlace_IdCreatedMapsToUsing(String name, String resource) throws IOException {
        APIResources apiResource = APIResources.valueOf(resource);
        System.out.println("API Name: " + apiResource.getResource());
        place_id=getJsonPath(response,"place_id");
        requestSpecification=given().spec(requestSpecification()).queryParam("place_id", place_id);
        userCallsWithHttpRequest(resource,"get");
        String actualName = getJsonPath(response,"name");
        assertEquals(name,actualName);
        System.out.println("name: "+name);
        System.out.println("actualName: "+actualName);
    }

    @Given("DeletePlace Payload")
    public void deleteplacePayload() throws IOException {
        requestSpecification=given().spec(requestSpecification()).body(testDataBuilder.deletePlacePayload(place_id));
    }
}