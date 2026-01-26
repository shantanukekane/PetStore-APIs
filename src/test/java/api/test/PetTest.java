package api.test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndpoints;
import api.payload.Pet.Category;
import api.payload.Pet.Pet;
import api.payload.Pet.Tag;
import io.restassured.response.Response;

public class PetTest {

	Faker faker;
	Pet petpayload;
	Category category;
	Tag tag;
	
	@BeforeClass
	public void SetUp()
	{
		petpayload = new Pet();
		faker = new Faker();
		category = new Category();
		tag = new Tag();
		
		 // Category
        category.setId(faker.idNumber().hashCode());
        category.setName(faker.dog().breed().toString());

        // Tag
        tag.setId(faker.number().hashCode());
        tag.setName("aggressive");
        
        // Pet
       
        petpayload.setStatus("available");
        
        petpayload.setId(faker.number().hashCode());
        petpayload.setName(faker.dog().name());
        petpayload.setCategory(category);
        petpayload.setStatus("available");
        petpayload.setPhotoUrls(List.of(faker.internet().url().toString()));

        petpayload.setTag(List.of(tag));
		
	}
	

	@Test(priority =  1)
	public void testPostPet()
	{
		Response response = PetEndpoints.CreatePet(petpayload);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 2)
	public void testGetPet()
	{
		Response response = PetEndpoints.ReadPet(this.petpayload.getId());
		
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().get("photoUrls[0]"), petpayload.getPhotoUrls().get(0));
		
		Assert.assertEquals(response.jsonPath().get("category.name"), petpayload.getCategory().getName());	
		
	}
	
	@Test(priority = 3)
	public void testUpdatePet()
	{
		    petpayload.setName(faker.dog().name());
	        petpayload.setCategory(category);
	        petpayload.setPhotoUrls(List.of(faker.internet().url().toString()));
	        petpayload.setStatus("pending");
		
		Response response = PetEndpoints.CreatePet(petpayload);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		// check the body is updated or not
		
		Response update_after_res = PetEndpoints.ReadPet(this.petpayload.getId());
		
		Assert.assertEquals(update_after_res.getStatusCode(), 200);
		Assert.assertEquals(update_after_res.jsonPath().getString("name"),petpayload.getName());
		
	}
	
	@Test(priority = 4)
	public void testUpdateTestfile()
	{
		Response response = PetEndpoints.UploadPetFile(this.petpayload.getId());
		
		response.then().log().all();
	}
	
	
	@Test(priority = 5)
	public void testgetpetStatus()
	{
		Response response = PetEndpoints.getPetStatus(petpayload.getStatus());
		response.then().log().body();		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		// create a json object class
		JSONArray jr = new JSONArray(response.asString());
		
		// Exacting the category name
		//String category_name = jr.getJSONObject(0).getJSONObject("category").get("name").toString();
		//System.out.println("category name of first object is: "+category_name);
		
		// Extracting the value of the status
		//String status = jr.getJSONObject(0).get("status").toString();
		//System.out.println("status of the pet is: "+status);
		
		// I wanted to extract all ids in console window
		/*
		for(int i = 0;i<jr.length();i++)
		{
			
			JSONObject obj = jr.getJSONObject(i);
			
			if(obj.has("id") && !obj.isNull("id"))
			{
				int ids = obj.getInt("id");
				System.out.println(ids);
				
			}
					
		}
		*/
		
		// want to Extract the category only
		
		for(int i = 0;i<jr.length();i++)
		{
			JSONObject obj = jr.getJSONObject(i);
			
			if(obj.has("category") && !obj.isNull("category"))
			{
				JSONObject cat = obj.getJSONObject("category");
				
				for(int j = 0;j<cat.length();j++)
				{
					String Categ = cat.toString(j);
					System.out.println(Categ);
				}
					
			}
		}
		
		
	}
	
	
    @Test(priority = 6)
	public void testDeletePetbyId()
	{
		Response response = PetEndpoints.DeletePet(this.petpayload.getId());
		Assert.assertEquals(response.statusCode(),200);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
