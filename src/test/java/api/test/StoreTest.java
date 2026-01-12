package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints;
import api.payload.Store;
import io.restassured.response.Response;

public class StoreTest {

	// global variable
	Faker faker;
	Store storepayload; 
	
	@BeforeClass
	public void setupData()
	{
		// object of global variables
		faker = new Faker();
		storepayload = new Store();
		
		storepayload.setId(faker.number().randomDigit());
		storepayload.setPetid(faker.number().randomDigit());
		storepayload.setQuantity(faker.number().randomDigit());
		storepayload.setShipdate(faker.date().toString());
		storepayload.setStatus("placed"); // placed or
		storepayload.setComplete(true); // true or false
		
	}
	
	@Test(priority = 1)
	public void testPoststoreOrder()
	{
		Response response = StoreEndPoints.createStore(storepayload);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 2)
	public void testGetStoreOrderById()
	{
	  Response 	response = StoreEndPoints.readstoreByOrderId(this.storepayload.getId());
	  
	  response.then().log().all();
	  
	  Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	//@Test(priority = 3)
	public void testUpdatestoreOrderById()
	{
		// updated data using payload
		
		storepayload.setQuantity(faker.number().randomDigit());
		storepayload.setShipdate(faker.date().toString());
		storepayload.setStatus("Not placed"); // placed or
		storepayload.setComplete(false); // true or false
		
	  Response 	responseAfterupdate = StoreEndPoints.updatestoreByOrderId(this.storepayload.getId(),storepayload);
	  
	  responseAfterupdate.then().log().all();
	  
	  Assert.assertEquals(responseAfterupdate.getStatusCode(), 200);
	  
	}
	
	@Test(priority = 3)
	public void testDeletestoreOrderById()
	{
		Response response = StoreEndPoints.deletestorebyOrderId(this.storepayload.getId());
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 4)
	public void testinventorystatus()
	{
		Response response = StoreEndPoints.readInventory();
		
		//response.then().extract().path("$");
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
	
	
	
}
