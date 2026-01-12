package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;


public class DDTest {

	User userpayload;
	
	@Test(priority = 1,dataProvider = "LoginData",dataProviderClass = DataProviders.class)
	public void testPostUser(String userid,String userName,String fname,String lname,String email,String pwd,String ph)
	{
		userpayload = new User();
		
		userpayload.setId(Integer.parseInt(userid));
		userpayload.setUsername(userName);
		userpayload.setFirstname(fname);
		userpayload.setLastname(lname);
		userpayload.setEmail(email);
		userpayload.setPassword(pwd);
		userpayload.setPhone(ph);
		
		Response response = UserEndpoints.createUser(userpayload);
		
		Assert.assertEquals(response.getStatusCode(),200);
		
	}
	
	
	@Test(priority = 2,dataProvider = "userNames",dataProviderClass = DataProviders.class)
	public void testGetUser(String userName)
	{
		Response response = UserEndpoints.ReadUser(userName);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
	@Test(priority = 3,dataProvider = "userNames",dataProviderClass = DataProviders.class)
	public void testDeleteUser(String userName)
	{
		Response response = UserEndpoints.DeleteUser(userName);
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
}
