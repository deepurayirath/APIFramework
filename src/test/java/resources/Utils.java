package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	public static RequestSpecification req;
	String finalresp;
	public RequestSpecification requestSpecification() throws IOException
	{
		if(req==null)
		{
		PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
		/*above PrintStream class will help to log all activities and FileOutputStream will create a new folder and start logging 
		 the logs in logging.txt file*/
		 req=new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl")).addQueryParam("key","qaclick123")
				 .addFilter(RequestLoggingFilter.logRequestTo(log)) //this is the method to log all the request details
				 .addFilter(ResponseLoggingFilter.logResponseTo(log)) //this is the method to log all the response
				.setContentType(ContentType.JSON).build();
		return req;
		}
		return req;
	}
	
	public static String getGlobalValue(String key) throws IOException
	
	/* creating a new method getGlobalValue to properties file and bring the value from that file to the above requestspecification class*/
	{
		Properties prop = new Properties(); /*we can use Properties class(create object for this class) and scan any file with .properties
		extension.
		FileInputStream helps to scan and read value from any file
		FileOutput Stream is to crreate a new file and write in it*/
		FileInputStream fis = new FileInputStream("C:\\Users\\deeps\\eclipse-workspace\\APIFramework\\src\\test\\java\\resources\\global.properties");
		/* Now lets give 'prop' object the knowledge of above file*/
		prop.load(fis);
		return prop.getProperty(key);
		
	}
	/*below utlity will parse the response Json and helps to get value of any required Key value from the response*/
	public String getJsonPath(Response response, String key)
	{
		finalresp = response.asString();
	    JsonPath js = new JsonPath(finalresp);
	    System.out.println(finalresp);
	    return js.get(key).toString();
	}

}
