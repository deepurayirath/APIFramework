package resources;

//enum is a special class in Java whihc has collection of constants and methods
public enum APIResources {

	AddPlaceAPI("/maps/api/place/add/json"),
	getPlaceAPI("/maps/api/place/get/json"),
	deletePlaceAPI("/maps/api/place/delete/json");
	
	//we have to declare a constructor.Constructor can be defined directly with above class name
	//declare resource as private String to make it available for all class
	private String resource;
	
	APIResources(String resource)
	{
		this.resource = resource;
	}
	
	public String getResource()
	{
		return resource;
	}
	
	
}
