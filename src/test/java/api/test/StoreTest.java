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

import api.endpoints.StoreEndPoints;
import api.payloads.Store;
import io.restassured.response.Response;

public class StoreTest 
{
	Store storePayload;
	Faker faker;
	Logger logger;
	
	@BeforeClass
	public void setUp()
	{
		storePayload = new Store();
		faker = new Faker();
		logger = LogManager.getLogger(this.getClass());
		storePayload.setId(faker.number().randomDigitNotZero());
		storePayload.setPetId(faker.idNumber().hashCode());
		storePayload.setQuantity(faker.number().randomDigitNotZero());
		storePayload.setShipDate(faker.date().birthday());
		storePayload.setStatus("palced");
		storePayload.setComplete(true);		
	}
	
	@Test(priority = 1)
	public void testCreateStore() throws InterruptedException
	{
		logger.info("*************Create Store Started*************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=StoreEndPoints.createStore(storePayload);
		response.then().statusCode(200);
		response.then().log().all();
		;});
		 logger.info("*************Create Store Ended*************");
	}
	
	@Test(priority = 2)
	public void tetGetStore() throws InterruptedException
	{
		logger.info("*************Get Store Started*************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=StoreEndPoints.getStore(storePayload.getId());
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("*************Get Store Ended*************");
	}
	
	@Test(priority = 3)
	public void tesDeleteStore() throws InterruptedException
	{
		logger.info("*************Delete Store Started*************");
		 await()
	        .atMost(30, TimeUnit.SECONDS)       // maximum wait time
	        .pollInterval(5, TimeUnit.SECONDS)  // how often to retry
	        .untilAsserted(() -> {
		Response response=StoreEndPoints.deleteStore(storePayload.getId());
		response.then().statusCode(200);
		response.then().log().all();});
		 logger.info("*************Delete Store Ednded*************");
	}
}
