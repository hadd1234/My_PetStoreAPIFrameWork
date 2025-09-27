package api.test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import static org.awaitility.Awaitility.await;

import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTest_DataDriven 
{
	Logger logger;
	@Test(priority = 1, dataProvider = "UsersData", dataProviderClass = DataProviders.class)
	public void createUser_DD(String UserID, String UserName, String FirstName, String LastName, String Email, String Password, String Phone) throws InterruptedException
	{
		User userPayload = new User();
		logger = LogManager.getLogger(this.getClass());
		userPayload.setId(Integer.parseInt(UserID));
		userPayload.setUsername(UserName);
		userPayload.setFirstName(FirstName);
		userPayload.setLastName(LastName);
		userPayload.setEmail(Email);
		userPayload.setPassword(Password);
		userPayload.setPhone(Phone);
		
		logger.info("***********Create User Data Driven Started*************");
		await()
        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
        .untilAsserted(() -> {
		Response response=UserEndPoints.createUser(userPayload);
		response.then().statusCode(200);
		response.then().log().all();});
		logger.info("***********Create User Data Driven Ednded*************");
		
	}
	
	@Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
	public void deleteUser_DD(String UserName) throws InterruptedException
	{
		logger.info("***********Delete User Data Driven Started*************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response resposne=UserEndPoints.deleteUser(UserName);
		resposne.then().statusCode(200);
		resposne.then().log().all();});
		 logger.info("***********Delete User Data Driven Ednded*************");
	}
}
