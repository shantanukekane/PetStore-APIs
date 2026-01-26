package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;


public class UserTest {

	Faker faker;  // global variable
	User Userpayload;
	
	public Logger logger;
	
	@BeforeClass
	public void Setup()
	{
		faker = new Faker();
		Userpayload = new User();
		
		Userpayload.setId(faker.idNumber().hashCode());
		Userpayload.setFirstname(faker.name().firstName());
		Userpayload.setLastname(faker.name().lastName());
		Userpayload.setPassword(faker.internet().password(5,10));
		Userpayload.setEmail(faker.internet().emailAddress());
		Userpayload.setUsername(faker.name().username());
		Userpayload.setPhone(faker.phoneNumber().cellPhone());
		
		logger = LogManager.getLogger(this.getClass());
		
	}
	
	
	@Test(priority = 1)
	void testPostUser()
	{
		logger.info("********* Create the User **********");
		
		Response response = UserEndpoints.createUser(Userpayload);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		logger.info("********* User is created **********");

	}
	
	@Test(priority = 2)
	void testGetUserbyName()
	{
		logger.info("********* Getting user information  ********");
		
		Response response = UserEndpoints.ReadUser(this.Userpayload.getUsername());
		
		response.then().log().all();
		
		Assert.assertEquals(response.jsonPath().get("email"),Userpayload.getEmail());
		Assert.assertEquals(response.jsonPath().get("username"),Userpayload.getUsername());
		Assert.assertEquals(response.jsonPath().get("password"),Userpayload.getPassword());


		
		Assert.assertEquals(response.getStatusCode(),200);
		
		
		
		
		
		logger.info("********* information  is displayed ********");

	}
	
	@Test(priority = 3)
	public void testUpdateUserByName()
	{
		logger.info("******* Update users information *********");
		
		// update data using payload
		Userpayload.setFirstname(faker.name().firstName());
		Userpayload.setLastname(faker.name().lastName());
		Userpayload.setEmail(faker.internet().emailAddress());
		Userpayload.setPassword(faker.internet().password(5,10));


		Response response = UserEndpoints.UpdateUser(this.Userpayload.getUsername(), Userpayload);
		
		response.then().log().all();
		
	    Assert.assertEquals(response.getStatusCode(), 200);		
	    
	    // check data is updated or not
	    
        Response responseAfterresp = UserEndpoints.ReadUser(this.Userpayload.getUsername());
		
	    responseAfterresp.then().log().all();
		
		Assert.assertEquals(responseAfterresp.getStatusCode(), 200);
		
		logger.info("*******  Displayed updated user info  *******");
		
	}
	
	@Test(priority = 4)
	public void testDeleteUserByName()
	{
		logger.info("****** before Deleting Users information ******");
		
		Response response = UserEndpoints.DeleteUser(this.Userpayload.getUsername());
				
		Assert.assertEquals(response.getStatusCode(), 200);	
		
		logger.info("****** After Deleing user information ******");

	}
	
	
	
	
	
}
