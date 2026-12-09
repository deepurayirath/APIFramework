package resources;

import java.util.ArrayList;
import java.util.List;

import POJO.AddPlacereqBody;
import POJO.reqlocation;

public class TestDataBuild {
	
	
	public AddPlacereqBody addPlacePayload(String name ,String language ,String address)
	
	/*we can dynamically use different data sets rather than hardcoding everything in this TestDataBuild class file
	 * by using the Cucumber.feature file using Examples*/
	{
		AddPlacereqBody ap = new AddPlacereqBody(); //create an object for the main Pojo class
		//set values for each key value pair
		ap.setAccuracy(50);
		ap.setAddress(address);
		ap.setName(name);
		ap.setLanguage(language);
		ap.setPhone_number("(+91) 983 893 3937");
		ap.setWebsite("http://google.com");
		List<String> myList = new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shop");
		ap.setTypes(myList);
		reqlocation reqloc = new reqlocation();
		ap.setLocation(reqloc);
		reqloc.setLat(-38.383494);
		reqloc.setLng(33.427362);
		return ap;
	}
	
	public String deletePlacePayload(String place_Id) //creating a method for delete payload
	{
		return "{\r\n    \"place_id\":\""+place_Id+"\"\r\n}\r\n";
	}

}
