package api.endpoints;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.Store;

public class StoreEndPoints {

	
	public static Response createStore(Store payload)
	{
		Response response = given()
		  .contentType("application/json")
		  .accept("application/json")
		  .body(payload)
		  
		
		.when()
		  .post(Routes.post_store_url);
		  
		return response;
	}
	
	public static Response readstoreByOrderId(int id)
	{
	  Response 	response = given()
		  .pathParam("id", id)
				
		
		.when()
		 .get(Routes.get_store_url);
	  
	  return response;
	}
	
    public static Response updatestoreByOrderId(int id,Store payload)
	{
	   Response response = given()
		  .contentType("application/json")
		  .accept("application/json")
		  .body(payload)
		  .pathParam("id", id)
		
		.when()
		 .put(Routes.update_store_url);
	
	    return response;
	}
	
	
	public static Response deletestorebyOrderId(int id)
	{
	 Response response = given()
		  .pathParam("id", id)
		
		.when()
		  .delete(Routes.delete_store_url);
	
	  return response;
	}
	
	public static Response readInventory()
	{
	 Response response = given()
		   .accept("application/json")
		
		.when()
		  .get(Routes.get_inv_url);
		
		return response;
	}
	
	
}
