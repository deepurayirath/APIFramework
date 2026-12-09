package stepDefenitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	
	//used to run certain precondition tests before running the main test
	//we can use annotations
	
	@Before("@DeletePlace") // This means -Before i run DeletPlace, i have to execute the below method first
	public void beforeScenario() throws IOException {
		//here write code that will give u place ID
		// bring logic to run this only when placeId id is null.
		//lets create object for addplace method from Step defenition 
		
		StepDefinition m = new StepDefinition();
		if(StepDefinition.place_id == null)  //logic  to run this only when place ID is null. Also place ID is static so u should call
			//with class name instead of object created for the class
		{
		m.add_place_payload_with("Deeps", "French", "1108 HIDDEN RIDGE");
		m.user_calls_with_http_request("AddPlaceAPI", "POST");
		m.verify_place_id_created_maps_to_using("Deeps", "getPlaceAPI");
		}
		
	}
}
