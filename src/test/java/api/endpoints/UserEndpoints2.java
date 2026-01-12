package api.endpoints;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;

// here we create endpoints for Create,Read,Update,Delete CRUD operations

public class UserEndpoints2 {

	// method created for getting url from routes.properties file
	public static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes"); // load properties file
		return routes;
	}
	
	
	
	public static Response createUser(User payload)
	{
		String post_url = getURL().getString("postuser_url");
		
		
	 Response response =	given()
		 .contentType("application/json")
		 .accept("application/json")
		 .body(payload)
		
		
		.when()
		  .post(post_url);
	
	  return response;
		
	}
	
	
    public static Response ReadUser(String userName)
	{
    	String get_url = getURL().getString("getuser_url");
    	
    	Response response =  given()
    			 .pathParam("username", userName)
   
  
		.when()
		.get(get_url);
		
		return response;
		
	}
	
	public static Response UpdateUser(String userName,User payload)
	{
		
		String update_url = getURL().getString("updateuser_url");
		
		Response response = given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		.pathParam("username", userName)
		
		
		
		.when()
		  .put(update_url);
		
		return response;
	}
	
	public static Response DeleteUser(String userName)
	{
		String delete_url = getURL().getString("deleteuser_url");
		
		Response response = given()
		  .pathParam("username", userName)
		
		
		.when()
		.delete(delete_url);
		
		return response;
	}
	
	
	
	
	
	
	
	
}
