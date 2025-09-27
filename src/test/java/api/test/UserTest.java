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
import api.payloads.User;
import io.restassured.response.Response;

public class UserTest 
{
	User userPayload;
	Faker faker;
	Logger logger;
	
	@BeforeClass
	public void setUp()
	{
		userPayload = new User();
		faker = new Faker();
		logger= LogManager.getLogger(this.getClass());
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 8));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	}
	
	@Test(priority = 1)
	public void testPostUser() throws InterruptedException
	{
		System.out.println("User name is "+userPayload.getUsername());
		
		logger.info("******Creae User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints.createUser(userPayload);
		response.then().statusCode(200);
		response.then().log().all();
		});
		 logger.info("******Creae User Ended***********");
	}
	
	@Test(priority = 2)
	public void testGetUser() throws InterruptedException
	{
		System.out.println("User name is "+userPayload.getUsername());
		
		logger.info("******Get User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints.getUser(userPayload.getUsername());
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("******Get User Ended***********");
	}
	
	@Test(priority = 3)
	public void testUpdateUser() throws InterruptedException
	{	
		System.out.println("User name is "+userPayload.getUsername());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		logger.info("******Update User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints.updateUser(userPayload.getUsername(), userPayload);
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("******Update User Ended***********");
		
	}
	
	@Test(priority = 4)
	public void testDeleteUser() throws InterruptedException
	{
		System.out.println("User name is "+userPayload.getUsername());
		
		logger.info("******Delete User Started***********");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=UserEndPoints.deleteUser(userPayload.getUsername());
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("******Delete User Ended***********");
	}

}
