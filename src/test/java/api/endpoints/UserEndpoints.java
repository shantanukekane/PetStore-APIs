package api.endpoints;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;

// here we create endpoints for Create,Read,Update,Delete CRUD operations

public class UserEndpoints {

	public static Response createUser(User payload)
	{
	Response response =	given()
		 .contentType("application/json")
		 .accept("application/json")
		 .body(payload)
		
		
		.when()
		  .post(Routes.post_url);
	
	return response;
		
	}
	
	
    public static Response ReadUser(String userName)
	{
    	Response response =  given()
    			 .pathParam("username", userName)
   
  
		.when()
		.get(Routes.get_url);
		
		return response;
		
	}
	
	public static Response UpdateUser(String userName,User payload)
	{
		Response response = given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		.pathParam("username", userName)
		
		
		
		.when()
		  .put(Routes.update_url);
		
		return response;
	}
	
	public static Response DeleteUser(String userName)
	{
		Response response = given()
		  .pathParam("username", userName)
		
		
		.when()
		.delete(Routes.delete_url);
		
		return response;
	}
	
	
	
	
	
	
	
	
}
