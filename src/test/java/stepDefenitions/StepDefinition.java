package stepDefenitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*; //static package for Junit assert
import POJO.AddPlacereqBody;
import POJO.reqlocation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefinition extends Utils {
	 ResponseSpecification resp;
	 RequestSpecification respo;
	 Response response;
	 TestDataBuild data = new TestDataBuild();
	 static String place_id; //declaring it globally so that we can call it and use in any method.
	 
	 @Given("Add place Payload with {string} {string} {string}")
	 public void add_place_payload_with(String name, String language, String address) throws IOException {
	   /*Removed all data input details and placed it under a new class called TestDataBuild.
	    * Lets create a new utility class for generic request specifrcation and extends this class to Utils class to call 
	    * the methods in that utils class without creating an object*/
		 
		 
		
		 resp =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
	respo = given().spec(requestSpecification())
		.body(data.addPlacePayload(name,language,address));
	}
	 @When("user calls {string} with {string} http request")
	 public void user_calls_with_http_request(String resource, String method) {
	    // Write code here that turns the phrase above into concrete actions
		 //constructor will be called with value of resource which you pass
		
		APIResources resourceAPI = APIResources.valueOf(resource); //create an object for APIResource enum class
		System.out.println(resourceAPI.getResource());
		
		
		if(method.equalsIgnoreCase("POST")) {
			response = respo.when().post(resourceAPI.getResource()) //capture the response here
					.then().log().all() .spec(resp).extract().response();
			}
		else if(method.equalsIgnoreCase("GET")) {
			response = respo.when().get(resourceAPI.getResource()) //capture the response here
					.then().spec(resp).extract().response();
		}
	}
	@Then("the API call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
		
	    assertEquals(response.getStatusCode(),200);
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String value) {
	    // Write code here that turns the phrase above into concrete actions
	      //we can create a common utility to parse json response and extract values from it.
	    assertEquals(getJsonPath(response,key),value); //calling getJsonPath method from Utils class and passing arguements.
	   
	    
	}
	
	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		/* resource here will come from the frature file( in this case it will be getPlaceAPI) and the value for that will come from 
		 * APIResources.java file.
		 * Based on Method name passed( in this case its GET), it will get the request specification details from above when method
		 * user_calls_with_http_request.*/
		place_id=getJsonPath(response,"place_id");
		respo = given().log().all().spec(requestSpecification()).queryParam("place_id",place_id);
		user_calls_with_http_request(resource,"GET");
		String actualname = getJsonPath(response,"name"); //get the value for name from the response
		assertEquals(expectedName,actualname); //compare the name in response and name in testdata file matches or not using assertEquals
		
	}
	@Given("Delete Place Payload")
	public void delete_place_payload() throws IOException {
	   respo =  given().log().all().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	}
	

}
