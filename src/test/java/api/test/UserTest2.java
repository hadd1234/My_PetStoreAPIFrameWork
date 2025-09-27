package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import static org.awaitility.Awaitility.await;

import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payloads.User;
import io.restassured.response.Response;

public class UserTest2 
{
	User userPayload1;
	Faker faker;
	Logger logger;
	

	@BeforeClass
	public void setUp()
	{
		userPayload1 = new User();
		faker = new Faker();
		logger= LogManager.getLogger(this.getClass());
		userPayload1.setId(faker.idNumber().hashCode());
		userPayload1.setUsername(faker.name().username());
		userPayload1.setFirstName(faker.name().firstName());
		userPayload1.setLastName(faker.name().lastName());
		userPayload1.setEmail(faker.internet().safeEmailAddress());
		userPayload1.setPassword(faker.internet().password(5, 8));
		userPayload1.setPhone(faker.phoneNumber().cellPhone());
	}
	
	@Test(priority = 1)
	public void testPostUser() throws InterruptedException
	{
		System.out.println("User name is "+this.userPayload1.getUsername());
		
		logger.info("******Creae User Started***********");
		
		Response response=UserEndPoints2.createUser(this.userPayload1);
		response.then().statusCode(200);
		response.then().log().all();
		
		 logger.info("******Creae User Ended***********");
	}
	
	@Test(priority = 2)
	public void testGetUser() throws InterruptedException
	{
		System.out.println("User name is "+this.userPayload1.getUsername());
		
		logger.info("******Get User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints2.getUser(this.userPayload1.getUsername());
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("******Get User Ended***********");
	}
	
	@Test(priority = 3)
	public void testUpdateUser() throws InterruptedException
	{	
		System.out.println("User name is "+this.userPayload1.getUsername());
		userPayload1.setFirstName(faker.name().firstName());
		userPayload1.setLastName(faker.name().lastName());
		userPayload1.setEmail(faker.internet().safeEmailAddress());
		
		logger.info("******Update User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints2.updateUser(this.userPayload1.getUsername(), this.userPayload1);
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("******Update User Ended***********");
		
	}
	
	@Test(priority = 4)
	public void testDeleteUser() throws InterruptedException
	{
		System.out.println("User name is "+this.userPayload1.getUsername());
		
		logger.info("******Delete User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints2.deleteUser(this.userPayload1.getUsername());
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("******Delete User Ended***********");
	}

}
