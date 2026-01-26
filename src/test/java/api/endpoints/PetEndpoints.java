package api.endpoints;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import api.payload.Pet.Pet;

public class PetEndpoints {

	public static Response CreatePet(Pet payload)
	{
		Response response = given()
		 .contentType("application/json")
		 .accept("application/json")
		 .body(payload)
		 
		.when()
		  .post(Routes.post_peturl);
		
		return response;
		
	}
	
	
	
	public static Response ReadPet(int id)
	{
	  Response response = given()
		  .pathParam("id", id)
		
		.when()
		  .get(Routes.get_peturl);
		
		return response;
		
	}
	
	
	public static Response UpdatePet(Pet payload)
	{
		
		Response response = given()
		  .contentType("application/json")
		  .accept("application/json")
		  .body(payload)
		  //.pathParam("id", id)
		
		.when()
		  .put(Routes.put_peturl);
		
		return response;
	}
	
	
	public static Response DeletePet(int id)
	{
		Response response = given()
		.pathParam("id", id)
		
		.when()
		 .delete(Routes.delete_peturl);
		
		return response;
	}
	
	
	public static Response UploadPetFile(int id)
	{
		File myfile1 = new File("D:\\APITesting\\json data\\Gene AI.txt");
		//File myfile2 = new File("D:\\APITesting\\json data\\Text_2.txt");
	
		Response response = given()
		.multiPart("file",myfile1)
		//.multiPart("files",myfile2)		
		.contentType("multipart/form-data")
		//.accept("application/json")
		.pathParam("id", id)
		
		.when()
		  .post(Routes.post_petupload_url);
		
		return response;
	}
	
	
	public static Response getPetStatus(String status)
	{
	  Response response = given()
		  .queryParam("status", status)
		
		.when()
		  .get(Routes.get_petstatus_url);
	  
		return response;
	}
	

	
}
